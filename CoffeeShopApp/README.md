# Daftar Coffee Shop Favorit

## Identitas
| | |
|---|---|
| **Nama** | Tangguh Reksa Hfiy |
| **NIM** | L0125132 |
| **Kelas** | C |

## Deskripsi Program
Daftar Coffee Shop Favorit adalah aplikasi desktop berbasis Java untuk membantu siapa saja di Indonesia yang sedang berkunjung ke suatu daerah atau mencari rekomendasi coffee shop di sekitar mereka. Setiap kedai ditampilkan dengan detail yang cukup untuk pecinta kopi, yaitu lokasi, biji kopi yang digunakan, keunikan rasanya, menu andalan, fasilitas, harga rata-rata, dan rating, sehingga pengguna bisa memilih tempat yang sesuai selera. Data ditampilkan dalam tabel, dapat dicari dan diurutkan, serta disimpan ke file CSV. Data dapat ditambahkan oleh siapa saja sesuai kondisi di lapangan, dan direncanakan dicek admin terlebih dahulu agar kualitas informasi tetap terjaga. Ke depannya, program dapat dikembangkan dengan katalog per daerah di seluruh Indonesia, foto tempat dan kopi, serta daftar menu lengkap.

### Fitur
- **Create**: tambah data coffee shop baru (ID dibuat otomatis)
- **Read**: data tampil di tabel dan dimuat dari CSV saat program dibuka
- **Update**: klik baris di tabel, ubah isi form, klik **Ubah**
- **Delete**: klik baris di tabel, klik **Hapus** (ada konfirmasi)
- **Cari**: mencari di semua kolom teks (nama, lokasi, biji kopi, keunikan, menu, fasilitas)
- **Urutkan**: berdasarkan ID, rating tertinggi, harga termurah, atau nama A-Z
- **Info**: total kedai dan rata-rata rating

### Kolom Data
| Kolom | Keterangan |
|---|---|
| ID | Nomor otomatis |
| Nama Kedai | Nama coffee shop |
| Lokasi | Alamat / daerah |
| Biji Kopi | Jenis biji yang dipakai (mis. Arabika Gayo) |
| Keunikan Biji | Ciri khas rasa / proses biji kopi |
| Menu Andalan | Menu yang direkomendasikan |
| Fasilitas | Keunggulan kedai (rooftop, WiFi, dll.) |
| Harga Rata-rata | Dalam Rupiah |
| Rating | 1 sampai 5 |

## Penerapan Materi
| Materi | Penerapan |
|---|---|
| File I/O | `BufferedReader` dan `BufferedWriter` pada `FileHandler.java` |
| Java Exception | `IOException`, `NumberFormatException`, `IllegalArgumentException` (input kosong, harga negatif, rating di luar 1-5) |
| String Operation | `trim()`, `split()`, `replace()`, `toLowerCase()`, `contains()`, `String.join()`, `String.format()` |
| Collections | `ArrayList<CoffeeShop>` dan `Comparator` untuk mengurutkan |
| OOP | Enkapsulasi pada class `CoffeeShop` (atribut private + getter/setter) |

## Struktur Project
```
CoffeeShopApp/
├── src/
│   ├── CoffeeShop.java   # class model
│   ├── FileHandler.java  # baca/tulis CSV
│   └── MainApp.java      # GUI utama
├── screenshots/          # screenshot GUI
├── coffeeshop.csv        # data
└── README.md
```

`FileHandler` mencari file CSV yang sudah ada di sekitar lokasi aplikasi, sehingga data project tetap dapat dimuat ketika aplikasi dijalankan dari folder kerja yang berbeda. Jika file belum ditemukan, aplikasi menggunakan `coffeeshop.csv` di folder kerja saat ini.

## Screenshot
**Tampilan utama dengan data di tabel**

![Tampilan utama](screenshots/GUI-1.png)

**Tampilan setelah tambah data**

![Form input](screenshots/GUI-2.png)

**Tampilan setelah melakukan fitur pencarian**

![Form input](screenshots/GUI-3.png)

**Tampilan setelah melakukan sorting berdasarkan Rating Tertinggi**

![Form input](screenshots/GUI-4.png)
