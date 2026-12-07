# Kamus Mini (Inggris → Indonesia)

## Tentang Project

Kamus Mini adalah aplikasi sederhana berbasis Java yang dibuat untuk membantu pengguna mencari arti kata dari bahasa Inggris ke bahasa Indonesia. Aplikasi ini dibuat untuk memenuhi tugas kelompok mata kuliah Struktur Data dengan menerapkan konsep HashMap sebagai tempat penyimpanan data kosakata. Pengguna cukup memasukkan kata bahasa Inggris, kemudian menekan tombol Terjemahkan untuk melihat hasil terjemahannya.


## Anggota Kelompok

| No | Nama                       | NIM             |
|----|----------------------------|-----------------|
| 1  | M. Haidar Amrullah         | 202510370110311 |
| 2  | Muhammad Danendra Alfaresa | 202510370110326 |


## Teknologi yang Digunakan

Bahasa pemrograman: Java

GUI: Java Swing

Struktur data: java.util.HashMap

IDE: IntelliJ IDEA


## Fitur

### 1. Tampilan GUI Interaktif
Dibangun dengan Java Swing: judul, kolom **Kata**, kolom **Terjemahan**, dan tombol **Terjemahkan**.

![Tampilan Awal](screenshots/tampilan-awal.png)

### 2. Pencarian Arti Kata
Pengguna dapat memasukkan kata bahasa Inggris pada kolom **Kata**. Setelah tombol **Terjemahkan** ditekan, arti kata akan ditampilkan pada kolom **Terjemahan**. Pencarian juga dapat dilakukan dengan menekan tombol **Enter**. Input tidak peka huruf besar/kecil dan spasi di awal/akhir diabaikan.

![Hasil Terjemahan](screenshots/hasil-terjemahan.png)

### 3. Penggunaan `java.util.HashMap`
Program menggunakan `HashMap<String, String>` untuk menyimpan pasangan data kata bahasa Inggris sebagai Key dan arti bahasa Indonesia sebagai Value. Dengan HashMap, program dapat mencari arti kata menggunakan method `get()` tanpa harus mencari data satu per satu.

### 4. Data Minimal 100 Kosakata
Di dalam aplikasi terdapat **123 kosakata** bahasa Inggris beserta terjemahannya ke bahasa Indonesia. Kosakata tersebut mencakup beberapa kategori seperti alam, keluarga, profesi, benda, makanan, warna, sifat, kata kerja, dan istilah komputer.

### 5. Penanganan Exception
Jika `get(k)` bernilai `null`, program melempar `KataTidakDitemukanException` (exception buatan sendiri) lalu menampilkan peringatan **"Kata tidak ada di kamus"**.

![Kata Tidak Ditemukan](screenshots/kata-tidak-ada.png)

### 6. Peringatan Input Kosong
Jika pengguna menekan tombol **Terjemahkan** tanpa memasukkan kata, aplikasi akan menampilkan peringatan agar pengguna mengisi kata terlebih dahulu.

![Input Kosong](screenshots/input-kosong.png)

## Cara Menjalankan

Pastikan JDK sudah terpasang.

```bash
cd src
javac KamusMini.java
java KamusMini
```

## Struktur Repository

```
.
├── src/
│   └── KamusMini.java
├── screenshots/
│   ├── tampilan-awal.png
│   ├── hasil-terjemahan.png
│   ├── kata-tidak-ada.png
│   └── input-kosong.png
└── README.md
```

## Pembagian Tugas Kelompok
Dalam pengerjaan project ini, kami membagi tugas agar proses pembuatan aplikasi dan dokumentasi dapat berjalan dengan baik.

**1. M. Haidar Amrullah**

Ikut mengembangkan program Kamus Mini menggunakan Java.
Membantu implementasi HashMap sebagai penyimpanan data kosakata.
Berkontribusi dalam pembuatan tampilan **GUI** dan fitur pencarian terjemahan.
Membantu pengujian program dan memastikan fitur berjalan dengan baik.
Ikut menyusun **README** dan memberikan penjelasan mengenai cara kerja program.

**2. Muhammad Danendra Alfaresa**

Ikut mengembangkan dan menyempurnakan program Kamus Mini menggunakan Java.
Membantu pengelolaan data kosakata dan penerapan fitur pencarian menggunakan HashMap.
Berkontribusi dalam pengujian fitur serta penanganan input yang tidak sesuai.
Mengelola repository project dan proses upload file ke GitHub.
Menyusun **README**, mengambil screenshot, dan membuat dokumentasi mengenai fitur aplikasi.
