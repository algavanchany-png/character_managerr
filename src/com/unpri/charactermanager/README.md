# Character Manager v0.6

Aplikasi **Character Manager** merupakan aplikasi desktop berbasis Java Swing untuk mengelola data karakter. Proyek ini dikembangkan menggunakan konsep Model-View-Controller (MVC) dengan fokus pada pengelolaan data, pembuatan form input, validasi, dan pembaruan tampilan.

---

## 1. Identitas Proyek

| Keterangan | Detail |
|---|---|
| Nama Proyek | Character Manager |
| Versi | 0.6 |
| Mata Kuliah | Java Visual |
| Tugas | TP14 – AP19 |
| Bahasa Pemrograman | Java |
| GUI Framework | Java Swing |
| IDE | Visual Studio Code |
| JDK | JDK 17 |
| NIM | 253303621269 |
| Program Studi | Sarjana Sistem Informasi |

## 2. Tujuan Pengembangan

Pengembangan TP14 – AP19 bertujuan untuk menerapkan form input karakter, validasi data pada View dan Model, serta memperbarui daftar karakter secara otomatis setelah data berhasil ditambahkan.

Tujuan khusus:
1. Membuat form input menggunakan komponen Java Swing.
2. Menerapkan validasi nama dan level karakter.
3. Mencegah penambahan nama karakter duplikat.
4. Memisahkan validasi antarmuka dan aturan bisnis.
5. Memperbarui daftar karakter dan statistik secara otomatis.
6. Mendokumentasikan hasil pengujian aplikasi.

## 3. Struktur Proyek

```text
src/
└── com/
    └── unpri/
        └── charactermanager/
            ├── Main.java
            ├── model/
            │   ├── Character.java
            │   ├── CharacterManager.java
            │   └── CharacterType.java
            └── view/
                ├── AppTheme.java
                ├── CharacterFormPanel.java
                └── MainWindow.java

docs/
└── screenshots/
    ├── nama-kosong.png
    ├── nama-duplikat.png
    └── karakter-berhasil.png
```

## 4. TP14 – AP19: Form Input, Validasi & Analisis MVC

Bagian ini merupakan implementasi utama tugas TP14 – AP19. Pengembangan dilakukan pada bagian View dan Model untuk memastikan data karakter yang dimasukkan pengguna sesuai dengan ketentuan aplikasi.

### 4.1 Implementasi CharacterFormPanel

`CharacterFormPanel` dibuat di dalam package:

```java
com.unpri.charactermanager.view
```

Class ini bertanggung jawab menyediakan form input karakter dan menangani validasi awal sebelum data diteruskan ke proses penambahan karakter.

Komponen yang digunakan:

| Komponen | Fungsi |
|---|---|
| `JTextField` | Memasukkan nama karakter |
| `JComboBox<CharacterType>` | Memilih jenis karakter |
| `JSpinner` | Memasukkan level karakter |
| `JButton` | Menjalankan proses penambahan |
| `JLabel` | Menampilkan pesan validasi |

Komponen level menggunakan `SpinnerNumberModel` dengan konfigurasi:
- Nilai awal: 1
- Nilai minimum: 1
- Nilai maksimum: 99
- Kenaikan: 1

### 4.2 Validasi Nama Menggunakan validateName()

Validasi nama dilakukan melalui method `validateName()` pada `CharacterFormPanel`.

Pemeriksaan dilakukan secara berurutan:

1. Memastikan nama tidak kosong.
2. Memeriksa panjang nama.
3. Memastikan nama tidak mengandung spasi ganda.
4. Memeriksa format karakter yang diperbolehkan.
5. Memastikan nama belum digunakan oleh karakter lain.

Nama dibersihkan menggunakan `trim()` untuk menghilangkan spasi di awal dan akhir input.

Jika input tidak valid, aplikasi:
- Menampilkan pesan kesalahan pada form.
- Mengubah border `JTextField` menjadi merah.
- Mengembalikan fokus ke kolom nama agar pengguna dapat memperbaiki input.
- Mengembalikan border ke kondisi semula setelah validasi berhasil.

### 4.3 Validasi Spinner Menggunakan commitEdit()

Sebelum mengambil nilai dari `JSpinner`, aplikasi memanggil `commitEdit()`.

Method tersebut memastikan nilai yang sedang diketik pengguna dikonversi dan diterapkan ke model spinner.

Jika nilai tidak dapat dikonversi, aplikasi menangani `ParseException` dan menampilkan pesan kesalahan sehingga input tidak langsung diproses.

### 4.4 Pengecekan Nama Duplikat Menggunakan isNameTaken()

Pengecekan nama duplikat dilakukan melalui method:

```java
isNameTaken(String name)
```

Method ini berada di class `CharacterManager`.

Pemeriksaan dilakukan dengan membandingkan nama karakter yang dimasukkan dengan nama karakter yang sudah tersimpan. Perbandingan menggunakan `equalsIgnoreCase()` sehingga perbedaan huruf besar dan kecil tidak membuat nama dianggap berbeda.

Contoh:

| Nama Pertama | Nama Kedua | Hasil |
|---|---|---|
| Arjuna | arjuna | Duplikat |
| Merlin | MERLIN | Duplikat |
| Athena | Gatotkaca | Tidak duplikat |

Dengan demikian, aplikasi mencegah pengguna menambahkan karakter dengan nama yang sudah digunakan.

### 4.5 Validasi Aturan Bisnis pada Model

Validasi aturan bisnis diterapkan pada class `Character.java`.

Pemeriksaan meliputi:
- Nama karakter tidak boleh kosong.
- Jenis karakter tidak boleh null.
- Level karakter harus berada pada rentang 1–99.
- Karakter dengan jenis MAGE memiliki batas level maksimum 60.

Apabila data tidak memenuhi ketentuan, constructor akan menghasilkan `IllegalArgumentException`.

Validasi pada Model memastikan aturan bisnis tetap berlaku meskipun objek dibuat dari bagian aplikasi selain form.

Model tidak menggunakan import `javax.swing` maupun `java.awt`, sehingga aturan bisnis tidak bergantung pada antarmuka pengguna.

### 4.6 Pembaruan Daftar Menggunakan refreshList()

Setelah karakter berhasil ditambahkan, `MainWindow` menjalankan method `refreshList()`.

Proses yang dilakukan:

1. Menghapus komponen daftar karakter sebelumnya menggunakan `removeAll()`.
2. Mengambil data terbaru dari `CharacterManager`.
3. Membuat kembali kartu untuk setiap karakter.
4. Memperbarui statistik karakter.
5. Memanggil `revalidate()` untuk menghitung ulang tata letak komponen.
6. Memanggil `repaint()` untuk menggambar ulang tampilan.

Penggunaan `revalidate()` dan `repaint()` memastikan daftar karakter yang baru ditambahkan langsung terlihat pada antarmuka aplikasi.

### 4.7 Alur Proses Penambahan Karakter

Alur penambahan karakter pada aplikasi:

```text
Pengguna mengisi form
        |
        v
Pengguna menekan tombol tambah
        |
        v
CharacterFormPanel melakukan validasi
        |
        v
Pengecekan nama duplikat
        |
        v
Validasi aturan bisnis pada Model
        |
        v
CharacterManager menyimpan karakter
        |
        v
MainWindow menjalankan refreshList()
        |
        v
Statistik dan daftar diperbarui
```

Jika validasi gagal, proses penambahan dihentikan dan pesan kesalahan ditampilkan pada form.

## 5. Dokumentasi Screenshot

Screenshot berikut merupakan bukti visual pengujian aplikasi. Simpan gambar asli pada folder `docs/screenshots/` dengan nama file yang sesuai.

### 5.1 Pengujian Nama Kosong

Menunjukkan respons aplikasi ketika pengguna menekan tombol tambah tanpa memasukkan nama karakter.

![Pengujian nama kosong](screenshots/karakterkosong.png)

### 5.2 Pengujian Nama Duplikat

Menunjukkan respons aplikasi ketika pengguna memasukkan nama karakter yang sudah terdaftar.

![Pengujian nama duplikat](screenshots/duplikat.png)

### 5.3 Pengujian Penambahan Berhasil

Menunjukkan karakter yang berhasil ditambahkan dan ditampilkan pada daftar karakter.

![Pengujian penambahan berhasil](screenshots/pengisian airin.png)

## 6. Tabel Pengujian

Pengujian dilakukan untuk memastikan form input, validasi View, validasi Model, dan pembaruan daftar berjalan sesuai ketentuan.

| No. | Skenario Pengujian | Hasil yang Diharapkan | Hasil Aktual |
|---|---|---|---|
| 1 | Nama dikosongkan | Muncul pesan nama wajib diisi dan border berubah merah. | Isi setelah pengujian |
| 2 | Nama kurang dari 3 karakter | Input ditolak karena panjang nama tidak memenuhi ketentuan. | Isi setelah pengujian |
| 3 | Nama lebih dari 20 karakter | Input ditolak karena melebihi batas panjang. | Isi setelah pengujian |
| 4 | Nama mengandung angka | Input ditolak karena format nama tidak sesuai. | Isi setelah pengujian |
| 5 | Nama mengandung spasi ganda | Input ditolak karena format nama tidak sesuai. | Isi setelah pengujian |
| 6 | Nama memiliki spasi di awal dan akhir | Spasi dibersihkan menggunakan `trim()`. | Isi setelah pengujian |
| 7 | Nama karakter sudah terdaftar | Input ditolak dan pesan duplikat ditampilkan. | Isi setelah pengujian |
| 8 | MAGE dengan level 61 | Input ditolak oleh validasi Model. | Isi setelah pengujian |
| 9 | Level karakter 0 atau 100 | Input ditolak karena level harus 1–99. | Isi setelah pengujian |
| 10 | Nama, jenis, dan level valid | Karakter berhasil disimpan dan ditampilkan pada daftar. | Isi setelah pengujian |

## 7. Analisis Implementasi MVC

Pada pengembangan ini, pembagian tanggung jawab dilakukan sebagai berikut:

| Bagian | Tanggung Jawab |
|---|---|
| Model | Mengelola data karakter dan menerapkan aturan bisnis. |
| View | Menampilkan form, menerima input, dan memberikan pesan validasi. |
| MainWindow | Menghubungkan proses penambahan karakter dengan pembaruan tampilan. |

Dalam implementasi ini, View masih berkomunikasi langsung dengan `CharacterManager` untuk melakukan pemeriksaan dan penambahan karakter. Pendekatan tersebut merupakan kompromi karena alur aplikasi masih sederhana.

Untuk pengembangan selanjutnya, penggunaan Controller terpisah dapat diterapkan agar ketergantungan antara View dan Model semakin berkurang.

## 8. Conventional Commits

Pengelolaan perubahan kode menggunakan format Conventional Commits agar riwayat pengembangan lebih mudah dibaca.

| Prefix | Keterangan |
|---|---|
| `feat:` | Menambahkan fitur baru. |
| `fix:` | Memperbaiki kesalahan. |
| `docs:` | Memperbarui dokumentasi. |
| `refactor:` | Merapikan kode tanpa mengubah fungsi. |
| `test:` | Menambahkan atau memperbaiki pengujian. |


## 9. Dokumen Analisis TP14

Dokumen analisis berisi pembahasan mengenai implementasi form input, validasi, pemisahan View dan Model, serta hasil pengujian.

**Google Docs:** [(https://docs.google.com/document/d/1A__lbv_HcPDr_DfSO59O-ahSGwlVQLgAVa_PhR1GrC8/edit?usp=sharing)]

## 10. Kesimpulan

Melalui TP14 – AP19, aplikasi Character Manager berhasil dikembangkan dengan penambahan form input dan mekanisme validasi data. Validasi pada View membantu pengguna memasukkan data sesuai format, sedangkan validasi pada Model menjaga aturan bisnis dan integritas data.

Penggunaan `isNameTaken()` membantu mencegah nama duplikat, sedangkan `refreshList()`, `revalidate()`, dan `repaint()` memastikan perubahan data langsung ditampilkan pada antarmuka. Implementasi ini menjadi dasar pengembangan aplikasi Character Manager pada tahap berikutnya.
