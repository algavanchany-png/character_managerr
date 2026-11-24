# Character Manager

Aplikasi Java berbasis GUI menggunakan Java Swing untuk mengelola data karakter game.

Project ini dikembangkan sebagai bagian dari mata kuliah Java Visual
Universitas Prima Indonesia.

---

## Informasi Project

- Project: Character Manager
- Sprint: #6
- Tugas: TP14 - Form Input, Validasi & Analisis MVC
- Bahasa Pemrograman: Java
- GUI Framework: Java Swing
- JDK: 17+
- Arsitektur: Model-View-Controller (MVC)

---

## Fitur Aplikasi

1. Menampilkan daftar karakter.
2. Menambahkan karakter baru melalui form.
3. Memilih tipe karakter:
   - WARRIOR
   - MAGE
   - ARCHER
4. Mengatur level karakter dari 1 sampai 99.
5. Memvalidasi nama karakter.
6. Mencegah penggunaan nama karakter yang sama.
7. Membatasi level MAGE maksimal 60.
8. Menampilkan pesan kesalahan dan keberhasilan.
9. Memperbarui daftar karakter secara langsung setelah penambahan.

---

## Struktur Folder

src/
└── com/unpri/charactermanager/
    ├── Main.java
    ├── model/
    │   ├── Character.java
    │   ├── CharacterManager.java
    │   └── CharacterType.java
    └── view/
        ├── AppTheme.java
        ├── MainWindow.java
        └── CharacterFormPanel.java

---

## Sistem Validasi

### 1. Validasi pada View

Validasi dilakukan sebelum data dikirim ke Model.

Urutan validasi nama:

1. Nama tidak boleh kosong.
2. Nama maksimal 20 karakter.
3. Nama tidak boleh memiliki spasi ganda.
4. Nama hanya boleh menggunakan huruf, spasi, tanda hubung, dan apostrof.
5. Nama tidak boleh sama dengan karakter yang sudah terdaftar.

### 2. Validasi pada Model

Model bertugas menjaga aturan bisnis aplikasi.

Aturan validasi:

- Nama karakter tidak boleh kosong.
- Tipe karakter tidak boleh null.
- Level karakter harus berada pada rentang 1–99.
- Karakter MAGE memiliki level maksimal 60.
- Nama karakter tidak boleh duplikat.

Validasi Model tetap diperlukan agar aturan bisnis tidak hanya bergantung pada tampilan aplikasi.

---

## Pengujian Aplikasi

| No. | Skenario Pengujian | Hasil yang Diharapkan |
|---|---|---|
| 1 | Nama dikosongkan | Pesan nama wajib diisi |
| 2 | Nama lebih dari 20 karakter | Pesan batas karakter |
| 3 | Nama menggunakan angka | Pesan format tidak valid |
| 4 | Nama menggunakan spasi ganda | Pesan format tidak valid |
| 5 | Nama karakter duplikat | Pesan nama sudah digunakan |
| 6 | Level kurang dari 1 | Data ditolak |
| 7 | MAGE dengan level 61 | Data ditolak |
| 8 | Data karakter valid | Karakter berhasil ditambahkan |

---

## Screenshot Aplikasi

### 1. Validasi Nama Kosong

### 2. Validasi Nama Duplikat

Tambahkan screenshot ketika pengguna memasukkan nama karakter yang sudah terdaftar.

### 3. Penambahan Karakter Berhasil

Tambahkan screenshot ketika karakter berhasil ditambahkan dan muncul pada daftar karakter.

![Karakter Berhasil Ditambahkan](screenshots/OUTPUT TERMINAL SPRINT-6.png)

---

## Analisis MVC

Pada Sprint #6, aplikasi menerapkan validasi pada View dan Model.

View bertanggung jawab memeriksa input pengguna dan memberikan pesan kesalahan secara langsung. Model bertanggung jawab menjaga aturan bisnis agar data yang tidak valid tidak dapat disimpan.

Pemisahan ini membuat aplikasi lebih aman, terstruktur, dan mudah dikembangkan.

Dalam implementasi ini, ActionListener digunakan untuk menangani tombol submit. View juga memanggil CharacterManager secara langsung untuk menambahkan karakter. Pendekatan tersebut dipilih agar implementasi tetap sederhana, meskipun pada pengembangan berikutnya proses tersebut dapat dipindahkan ke Controller agar pemisahan MVC menjadi lebih baik.

---

## Cara Menjalankan

1. Pastikan JDK 17 atau versi lebih baru sudah terpasang.
2. Buka project menggunakan Visual Studio Code.
3. Pastikan Extension Pack for Java sudah terpasang.
4. Buka file Main.java.
5. Jalankan program menggunakan tombol Run.

---

## Developer

Universitas Prima Indonesia  
Fakultas Sains dan Teknologi  
Program Studi Sistem Informasi