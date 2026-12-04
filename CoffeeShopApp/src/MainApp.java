import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 * Class utama: GUI Swing untuk aplikasi Daftar Coffee Shop Favorit.
 * Fitur: Tambah, Ubah, Hapus, Cari, Urutkan, simpan otomatis ke CSV.
 */
public class MainApp extends JFrame {

    // Collections: dataList = semua data, tampil = data yang sedang tampil di tabel
    private List<CoffeeShop> dataList = new ArrayList<>();
    private List<CoffeeShop> tampil = new ArrayList<>();

    private DefaultTableModel tableModel;
    private JTable table;

    private JTextField txtNama = new JTextField();
    private JTextField txtLokasi = new JTextField();
    private JTextField txtBiji = new JTextField();
    private JTextField txtKeunikan = new JTextField();
    private JTextField txtMenu = new JTextField();
    private JTextField txtFasilitas = new JTextField();
    private JTextField txtHarga = new JTextField();
    private JTextField txtRating = new JTextField();

    private JTextField txtCari = new JTextField(20);
    private JComboBox<String> cmbUrut = new JComboBox<>(new String[]{
            "Urutkan: Default (ID)", "Rating tertinggi", "Harga termurah", "Nama A-Z"});
    private JLabel lblInfo = new JLabel();

    public MainApp() {
        setTitle("Daftar Coffee Shop Favorit");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(1150, 650);
        setMinimumSize(new Dimension(900, 560));
        setLocationRelativeTo(null);

        muatData();
        buatTampilan();
        refreshTable();
    }

    // ==================== TAMPILAN ====================
    private void buatTampilan() {
        setLayout(new BorderLayout(10, 10));

        // --- Form input (atas) ---
        JPanel panelForm = new JPanel(new GridLayout(4, 4, 8, 8));
        panelForm.setBorder(BorderFactory.createTitledBorder("Form Data Coffee Shop"));
        panelForm.add(new JLabel("Nama Kedai"));        panelForm.add(txtNama);
        panelForm.add(new JLabel("Lokasi"));            panelForm.add(txtLokasi);
        panelForm.add(new JLabel("Biji Kopi"));         panelForm.add(txtBiji);
        panelForm.add(new JLabel("Keunikan Biji"));     panelForm.add(txtKeunikan);
        panelForm.add(new JLabel("Menu Andalan"));      panelForm.add(txtMenu);
        panelForm.add(new JLabel("Fasilitas"));         panelForm.add(txtFasilitas);
        panelForm.add(new JLabel("Harga Rata-rata (Rp)")); panelForm.add(txtHarga);
        panelForm.add(new JLabel("Rating (1-5)"));      panelForm.add(txtRating);

        // --- Tombol CRUD ---
        JButton btnTambah = new JButton("Tambah");
        JButton btnUbah = new JButton("Ubah");
        JButton btnHapus = new JButton("Hapus");
        JButton btnBersih = new JButton("Bersihkan Form");
        JPanel panelTombol = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
        panelTombol.add(btnTambah);
        panelTombol.add(btnUbah);
        panelTombol.add(btnHapus);
        panelTombol.add(btnBersih);

        JPanel panelAtas = new JPanel(new BorderLayout());
        panelAtas.setBorder(BorderFactory.createEmptyBorder(10, 10, 0, 10));
        panelAtas.add(panelForm, BorderLayout.CENTER);
        panelAtas.add(panelTombol, BorderLayout.SOUTH);
        add(panelAtas, BorderLayout.NORTH);

        // --- Pencarian & urutkan ---
        JButton btnCari = new JButton("Cari");
        JButton btnReset = new JButton("Reset");
        JPanel panelCari = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 5));
        panelCari.add(new JLabel("Cari:"));
        panelCari.add(txtCari);
        panelCari.add(btnCari);
        panelCari.add(btnReset);
        panelCari.add(cmbUrut);

        // --- Tabel ---
        String[] kolom = {"ID", "Nama Kedai", "Lokasi", "Biji Kopi", "Keunikan Biji",
                "Menu Andalan", "Fasilitas", "Harga (Rp)", "Rating"};
        tableModel = new DefaultTableModel(kolom, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // tabel hanya untuk dibaca, edit lewat form
            }
        };
        table = new JTable(tableModel);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.setRowHeight(24);
        int[] lebar = {40, 130, 160, 110, 200, 150, 200, 80, 55};
        for (int i = 0; i < lebar.length; i++) {
            table.getColumnModel().getColumn(i).setPreferredWidth(lebar[i]);
        }
        // Lebar kolom mengikuti ukuran yang ditentukan agar sesuai screenshot README.
        table.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        JPanel panelTengah = new JPanel(new BorderLayout());
        panelTengah.setBorder(BorderFactory.createEmptyBorder(0, 10, 0, 10));
        panelTengah.add(panelCari, BorderLayout.NORTH);
        panelTengah.add(new JScrollPane(table), BorderLayout.CENTER);

        add(panelTengah, BorderLayout.CENTER);

        // --- Label info (bawah) ---
        lblInfo.setBorder(BorderFactory.createEmptyBorder(0, 12, 8, 10));
        add(lblInfo, BorderLayout.SOUTH);

        // --- Event ---
        btnTambah.addActionListener(e -> tambahData());
        btnUbah.addActionListener(e -> ubahData());
        btnHapus.addActionListener(e -> hapusData());
        btnBersih.addActionListener(e -> kosongkanForm());
        btnCari.addActionListener(e -> refreshTable());
        txtCari.addActionListener(e -> refreshTable()); // tekan Enter
        btnReset.addActionListener(e -> {
            txtCari.setText("");
            cmbUrut.setSelectedIndex(0);
            refreshTable();
        });
        cmbUrut.addActionListener(e -> refreshTable());

        // Klik baris tabel -> isi form
        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                int row = table.getSelectedRow();
                if (row >= 0 && row < tampil.size()) {
                    isiForm(tampil.get(row));
                }
            }
        });
    }

    // ==================== FILE I/O ====================
    private void muatData() {
        try {
            dataList = FileHandler.load();
        } catch (IOException e) {
            tampilkanError("Gagal membaca file CSV: " + e.getMessage());
        }
    }

    private void simpanData() {
        try {
            FileHandler.save(dataList);
        } catch (IOException e) {
            tampilkanError("Gagal menyimpan file CSV: " + e.getMessage());
        }
    }

    // ==================== CRUD ====================
    private void tambahData() {
        try {
            CoffeeShop baru = ambilDariForm(buatIdBaru());
            dataList.add(baru);
            simpanData();
            refreshTable();
            kosongkanForm();
            JOptionPane.showMessageDialog(this, "Data berhasil ditambahkan.");
        } catch (NumberFormatException e) {
            tampilkanError("Harga harus berupa bilangan bulat dan Rating harus berupa angka!");
        } catch (IllegalArgumentException e) {
            tampilkanError(e.getMessage());
        }
    }

    private void ubahData() {
        int row = table.getSelectedRow();
        if (row < 0) {
            tampilkanError("Pilih dulu data di tabel yang ingin diubah.");
            return;
        }
        try {
            CoffeeShop lama = tampil.get(row);
            CoffeeShop baru = ambilDariForm(lama.getId());
            dataList.set(dataList.indexOf(lama), baru);
            simpanData();
            refreshTable();
            kosongkanForm();
            JOptionPane.showMessageDialog(this, "Data berhasil diubah.");
        } catch (NumberFormatException e) {
            tampilkanError("Harga harus berupa bilangan bulat dan Rating harus berupa angka!");
        } catch (IllegalArgumentException e) {
            tampilkanError(e.getMessage());
        }
    }

    private void hapusData() {
        int row = table.getSelectedRow();
        if (row < 0) {
            tampilkanError("Pilih dulu data di tabel yang ingin dihapus.");
            return;
        }
        CoffeeShop target = tampil.get(row);
        int pilihan = JOptionPane.showConfirmDialog(this,
                "Hapus data \"" + target.getNamaKedai() + "\"?",
                "Konfirmasi Hapus", JOptionPane.YES_NO_OPTION);
        if (pilihan == JOptionPane.YES_OPTION) {
            dataList.remove(target);
            simpanData();
            refreshTable();
            kosongkanForm();
        }
    }

    // ==================== TABEL (READ, CARI, URUTKAN) ====================
    private void refreshTable() {
        String kataKunci = txtCari.getText().trim().toLowerCase(); // String operation

        tampil.clear();
        for (CoffeeShop c : dataList) {
            if (kataKunci.isEmpty() || cocok(c, kataKunci)) {
                tampil.add(c);
            }
        }

        // Urutkan sesuai pilihan combo box
        switch (cmbUrut.getSelectedIndex()) {
            case 1:
                tampil.sort(Comparator.comparingDouble(CoffeeShop::getRating).reversed());
                break;
            case 2:
                tampil.sort(Comparator.comparingInt(CoffeeShop::getHargaRataRata));
                break;
            case 3:
                tampil.sort((a, b) -> a.getNamaKedai().compareToIgnoreCase(b.getNamaKedai()));
                break;
            default:
                tampil.sort(Comparator.comparingInt(CoffeeShop::getId));
        }

        tableModel.setRowCount(0);
        for (CoffeeShop c : tampil) {
            tableModel.addRow(new Object[]{
                    c.getId(), c.getNamaKedai(), c.getLokasi(), c.getBijiKopi(),
                    c.getKeunikanBiji(), c.getMenuAndalan(), c.getFasilitas(),
                    c.getHargaRataRata(), c.getRating()});
        }
        perbaruiInfo();
    }

    /** Cek apakah kata kunci ada di salah satu kolom teks (contains). */
    private boolean cocok(CoffeeShop c, String kataKunci) {
        String gabungan = String.join(" ", c.getNamaKedai(), c.getLokasi(), c.getBijiKopi(),
                c.getKeunikanBiji(), c.getMenuAndalan(), c.getFasilitas()).toLowerCase();
        return gabungan.contains(kataKunci);
    }

    private void perbaruiInfo() {
        double total = 0;
        for (CoffeeShop c : dataList) {
            total += c.getRating();
        }
        double rata = dataList.isEmpty() ? 0 : total / dataList.size();
        lblInfo.setText(String.format("Total kedai: %d  |  Ditampilkan: %d  |  Rata-rata rating: %.2f",
                dataList.size(), tampil.size(), rata));
    }

    // ==================== BANTUAN FORM ====================
    /** Membaca form, memvalidasi, lalu membuat objek CoffeeShop. */
    private CoffeeShop ambilDariForm(int id) {
        String nama = txtNama.getText().trim();
        String lokasi = txtLokasi.getText().trim();
        String biji = txtBiji.getText().trim();
        String keunikan = txtKeunikan.getText().trim();
        String menu = txtMenu.getText().trim();
        String fasilitas = txtFasilitas.getText().trim();
        String hargaStr = txtHarga.getText().trim();
        String ratingStr = txtRating.getText().trim().replace(",", "."); // 4,5 -> 4.5

        if (nama.isEmpty() || lokasi.isEmpty() || biji.isEmpty() || keunikan.isEmpty()
                || menu.isEmpty() || fasilitas.isEmpty() || hargaStr.isEmpty() || ratingStr.isEmpty()) {
            throw new IllegalArgumentException("Semua kolom wajib diisi!");
        }

        int harga = Integer.parseInt(hargaStr);      // bisa NumberFormatException
        double rating = Double.parseDouble(ratingStr); // bisa NumberFormatException

        if (harga < 0) {
            throw new IllegalArgumentException("Harga tidak boleh negatif!");
        }
        if (rating < 1 || rating > 5) {
            throw new IllegalArgumentException("Rating harus di antara 1 sampai 5!");
        }
        return new CoffeeShop(id, nama, lokasi, biji, keunikan, menu, fasilitas, harga, rating);
    }

    private void isiForm(CoffeeShop c) {
        txtNama.setText(c.getNamaKedai());
        txtLokasi.setText(c.getLokasi());
        txtBiji.setText(c.getBijiKopi());
        txtKeunikan.setText(c.getKeunikanBiji());
        txtMenu.setText(c.getMenuAndalan());
        txtFasilitas.setText(c.getFasilitas());
        txtHarga.setText(String.valueOf(c.getHargaRataRata()));
        txtRating.setText(String.valueOf(c.getRating()));
    }

    private void kosongkanForm() {
        txtNama.setText("");
        txtLokasi.setText("");
        txtBiji.setText("");
        txtKeunikan.setText("");
        txtMenu.setText("");
        txtFasilitas.setText("");
        txtHarga.setText("");
        txtRating.setText("");
        table.clearSelection();
    }

    /** ID otomatis: ID terbesar yang ada + 1. */
    private int buatIdBaru() {
        int max = 0;
        for (CoffeeShop c : dataList) {
            if (c.getId() > max) {
                max = c.getId();
            }
        }
        return max + 1;
    }

    private void tampilkanError(String pesan) {
        JOptionPane.showMessageDialog(this, pesan, "Error", JOptionPane.ERROR_MESSAGE);
    }

    // ==================== MAIN ====================
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MainApp().setVisible(true));
    }
}
