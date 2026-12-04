/**
 * Class model: merepresentasikan satu data coffee shop.
 * Menerapkan enkapsulasi (atribut private + getter/setter).
 */
public class CoffeeShop {
    private int id;
    private String namaKedai;
    private String lokasi;
    private String bijiKopi;
    private String keunikanBiji;
    private String menuAndalan;
    private String fasilitas;
    private int hargaRataRata;
    private double rating;

    public CoffeeShop(int id, String namaKedai, String lokasi, String bijiKopi,
                      String keunikanBiji, String menuAndalan, String fasilitas,
                      int hargaRataRata, double rating) {
        this.id = id;
        this.namaKedai = namaKedai;
        this.lokasi = lokasi;
        this.bijiKopi = bijiKopi;
        this.keunikanBiji = keunikanBiji;
        this.menuAndalan = menuAndalan;
        this.fasilitas = fasilitas;
        this.hargaRataRata = hargaRataRata;
        this.rating = rating;
    }

    // ===== Getter & Setter =====
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNamaKedai() { return namaKedai; }
    public void setNamaKedai(String namaKedai) { this.namaKedai = namaKedai; }

    public String getLokasi() { return lokasi; }
    public void setLokasi(String lokasi) { this.lokasi = lokasi; }

    public String getBijiKopi() { return bijiKopi; }
    public void setBijiKopi(String bijiKopi) { this.bijiKopi = bijiKopi; }

    public String getKeunikanBiji() { return keunikanBiji; }
    public void setKeunikanBiji(String keunikanBiji) { this.keunikanBiji = keunikanBiji; }

    public String getMenuAndalan() { return menuAndalan; }
    public void setMenuAndalan(String menuAndalan) { this.menuAndalan = menuAndalan; }

    public String getFasilitas() { return fasilitas; }
    public void setFasilitas(String fasilitas) { this.fasilitas = fasilitas; }

    public int getHargaRataRata() { return hargaRataRata; }
    public void setHargaRataRata(int hargaRataRata) { this.hargaRataRata = hargaRataRata; }

    public double getRating() { return rating; }
    public void setRating(double rating) { this.rating = rating; }

    /**
     * String operation: koma di dalam teks diganti titik koma (;)
     * supaya tidak bentrok dengan pemisah CSV.
     */
    private String bersihkan(String teks) {
        return teks.replace(",", ";").trim();
    }

    /** Mengubah objek menjadi satu baris CSV (String.join). */
    public String toCsv() {
        return String.join(",",
                String.valueOf(id),
                bersihkan(namaKedai),
                bersihkan(lokasi),
                bersihkan(bijiKopi),
                bersihkan(keunikanBiji),
                bersihkan(menuAndalan),
                bersihkan(fasilitas),
                String.valueOf(hargaRataRata),
                String.valueOf(rating));
    }
}
