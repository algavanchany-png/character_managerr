## TP12 — Character Manager Sprint #5 (Layout, UI Responsif & Analisis MVC)

### Wireframe
+---------------------------------------------------+
| NORTH: Header "CHARACTER MANAGER"                 |
|        Panel Statistik (GridLayout 2x2)           |
+------------------------------------+--------------+
| CENTER: JScrollPane                | EAST:        |
|  +--------------+ +--------------+ | ROLE LEGEND  |
|  | Aria (MAGE)  | | Kael (WARR.) | | (BoxLayout   |
|  | Lv/HP/ATK    | | Lv/HP/ATK    | |  Y_AXIS)     |
|  +--------------+ +--------------+ | - WARRIOR (2)|
|  | ... (8 kartu dalam grid 2 col)  | - MAGE (2)   |
|  +--------------+ +--------------+ | - ARCHER (2) |
|                                    | - ASSASSIN(2)|
+------------------------------------+--------------+
| SOUTH: Character Manager is running         v0.5  |
+---------------------------------------------------+
### Screenshot Aplikasi
**Ukuran Awal:**
![Ukuran Awal](screenshots/awal.png)

**Jendela Dilebarkan:**
![Jendela Dilebarkan](screenshots/lebar.png)

**Jendela Dikecilkan (Scrollbar Muncul):**
![Jendela Dikecilkan](screenshots/kecil.png)

### Tabel Pengamatan Resize
| Kondisi | Prediksi | Hasil |
|---|---|---|
| Ukuran awal | 8 kartu (grid 2 kolom), statistik, legenda 4 role, dan status bar tampil rapi | Sesuai, seluruh wilayah `BorderLayout` terlihat jelas |
| Jendela dilebarkan | Area `CENTER` melebar mengikuti jendela, `EAST` tetap ramping, `NORTH` & `SOUTH` membentang penuh | Sesuai, proporsi tetap rapi dan tidak ada komponen yang tumpang tindih |
| Jendela dikecilkan | `CENTER` menyusut dan scrollbar vertikal muncul otomatis | Sesuai, daftar kartu tetap bisa di-scroll tanpa memotong isi |

### Struktur Panel Bersarang
`MainWindow` menggunakan `BorderLayout` sebagai layout utama dengan empat wilayah terisi. Wilayah `NORTH` berisi panel pembungkus (`BorderLayout`) yang menampung header dan panel statistik `GridLayout(2, 2)`. Wilayah `CENTER` membungkus grid kartu 2 kolom (`GridLayout(0, 2)`) di dalam `BorderLayout.NORTH` panel pembungkus sebelum dimasukkan ke `JScrollPane` agar tinggi kartu tetap proporsional dan rapat ke atas saat jendela diperbesar. Sementara itu, wilayah `EAST` menggunakan `BoxLayout.Y_AXIS` dengan `strut` dan `glue` yang diturunkan dari `CharacterType.values()`, dan wilayah `SOUTH` menggunakan `BorderLayout` untuk menempatkan teks status di kiri dan `v0.5` di kanan.

### Alasan Panel Tambahan & Layout yang Ditolak
Panel tambahan yang dipilih adalah **panel statistik menggunakan `GridLayout(2, 2)`** di wilayah `NORTH` karena mampu menampilkan 4 informasi ringkas (Total Karakter, Rata-rata Level, jumlah Warrior, jumlah Mage) dengan ukuran sel seragam sehingga mudah dipindai. Layout yang ditolak untuk panel statistik ini adalah `FlowLayout` karena posisi label akan berpindah-pindah tidak teratur ketika ukuran jendela diubah.

### Link Analisis (Bagian D)
*((https://docs.google.com/document/d/1Kxv-E4ZcHrXY8oa1qOW9hKyvnrYYd0IZRMDx6knVnew/edit?tab=t.0))*