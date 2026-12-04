import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.net.URISyntaxException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

/**
 * Class untuk File I/O: membaca dan menyimpan data ke file CSV.
 */
public class FileHandler {
    public static final String FILE_NAME = "coffeeshop.csv";
    private static final String HEADER =
            "ID,NamaKedai,Lokasi,BijiKopi,KeunikanBiji,MenuAndalan,Fasilitas,HargaRataRata,Rating";

    /** Membaca semua data dari CSV. Jika file belum ada, kembalikan list kosong. */
    public static List<CoffeeShop> load() throws IOException {
        List<CoffeeShop> list = new ArrayList<>();
        File file = resolveFile();
        if (!file.exists()) {
            return list;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String baris = reader.readLine(); // lewati baris header
            while ((baris = reader.readLine()) != null) {
                if (baris.trim().isEmpty()) {
                    continue;
                }
                String[] kolom = baris.split(",", -1); // String operation: split
                if (kolom.length != 9) {
                    System.out.println("Baris dilewati (kolom tidak sesuai): " + baris);
                    continue;
                }
                try {
                    int id = Integer.parseInt(kolom[0].trim());
                    int harga = Integer.parseInt(kolom[7].trim());
                    double rating = Double.parseDouble(kolom[8].trim());
                    list.add(new CoffeeShop(id,
                            pulihkan(kolom[1]), pulihkan(kolom[2]), pulihkan(kolom[3]),
                            pulihkan(kolom[4]), pulihkan(kolom[5]), pulihkan(kolom[6]),
                            harga, rating));
                } catch (NumberFormatException e) {
                    System.out.println("Baris dilewati (angka tidak valid): " + baris);
                }
            }
        }
        return list;
    }

    /** Menyimpan seluruh data ke CSV (menimpa isi file lama). */
    public static void save(List<CoffeeShop> list) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(resolveFile()))) {
            writer.write(HEADER);
            writer.newLine();
            for (CoffeeShop c : list) {
                writer.write(c.toCsv());
                writer.newLine();
            }
        }
    }

    /**
     * Cari CSV di direktori project, karena working directory berbeda-beda
     * antara tombol Run VS Code dan terminal.
     */
    private static File resolveFile() {
        // Lokasi class biasanya berada di folder project/out atau project/src.
        try {
            Path location = Path.of(FileHandler.class.getProtectionDomain()
                    .getCodeSource().getLocation().toURI());
            if (!location.toFile().isDirectory()) {
                location = location.getParent();
            }
            for (Path dir = location; dir != null; dir = dir.getParent()) {
                File candidate = dir.resolve(FILE_NAME).toFile();
                if (candidate.isFile()) {
                    return candidate;
                }
            }
        } catch (URISyntaxException | NullPointerException ignored) {
            // Fallback ke working directory di bawah.
        }

        File nested = new File("CoffeeShopApp", FILE_NAME);
        if (nested.isFile()) {
            return nested;
        }
        return new File(FILE_NAME);
    }

    /** Mengembalikan titik koma (;) menjadi koma + ruang agar mudah dibaca. */
    private static String pulihkan(String teks) {
        return teks.replace(";", ",").trim();
    }
}
