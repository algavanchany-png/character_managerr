## TP8 — Character Manager Sprint #3 (MainWindow, Data Dinamis & Analisis MVC)

### Screenshot Aplikasi
**Sebelum perubahan data (5 karakter, Rata-rata Level: 13,80):**
![Sebelum Perubahan Data](screenshots/sebelum.png)

**Sesudah perubahan data (Aria diganti Nora Level 25, Rata-rata Level naik menjadi 16,40):**
![Sesudah Perubahan Data](screenshots/sesudah.png)

### Alur Data (MVC)
Pada aplikasi ini, `Main` bertugas sebagai titik masuk yang membuat objek `CharacterManager` (Model) dan mengisi daftar karakter awal. Objek `CharacterManager` tersebut kemudian dikirimkan ke `MainWindow` (View) di dalam `SwingUtilities.invokeLater()` agar antarmuka berjalan dengan aman pada Event Dispatch Thread (EDT). Di dalam `MainWindow`, data diambil dari `CharacterManager` lalu dirender secara dinamis ke komponen `JLabel` menggunakan perulangan (`for-each`), sementara nilai rata-rata level diambil langsung dari method `getAverageLevel()`. Pemisahan peran ini membuat tampilan otomatis mengikuti perubahan data di Model tanpa perlu menulis ulang komponen secara manual.

### Daftar Karakter & Alasan Pemilihan
- **Aria (`MAGE`, Level 12):** Karakter tipe sihir dengan level menengah sebagai data dasar pada kondisi awal (*before*).
- **Kael (`WARRIOR`, Level 15):** Karakter petarung garis depan dengan level seimbang untuk menjaga variasi tipe karakter.
- **Lyra (`ARCHER`, Level 10):** Karakter jarak jauh dengan level terendah untuk menunjukkan rentang level yang beragam.
- **Zane (`ASSASSIN`, Level 18):** Karakter dengan level tinggi pada kondisi awal untuk menyeimbangkan nilai rata-rata.
- **Bram (`WARRIOR`, Level 14):** Karakter tambahan untuk memenuhi syarat minimal 5 karakter sekaligus melengkapi variasi kekuatan tim.
- **Nora (`MAGE`, Level 25):** Karakter pengganti Aria pada kondisi *after* dengan level jauh lebih tinggi untuk membuktikan bahwa statistik Rata-rata Level otomatis berubah dari **13,80** menjadi **16,40**.

### Link Analisis (Bagian D)
[Google Docs — JavaVisual_TP08 (Analisis GUI & MVC)](https://docs.google.com/document/d/1p6KTD57snoFnnNvFjcAUuYns6qx6DNTkyY5xwwQHlKk/edit?usp=sharing)