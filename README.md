# Kamus Mini (Inggris → Indonesia)

Aplikasi GUI Java interaktif untuk menerjemahkan kosakata bahasa Inggris ke bahasa Indonesia.
Tugas kelompok mata kuliah **Struktur Data**.

## Anggota Kelompok

| No | Nama                       | NIM             |
|----|----------------------------|-----------------|
| 1  | M. Haidar Amrullah         | 202510370110311 |
| 2  | Muhammad Danendra Alfaresa | 202510370110326 |


## Fitur

### 1. Tampilan GUI Interaktif
Dibangun dengan Java Swing: judul, kolom **Kata**, kolom **Terjemahan**, dan tombol **Terjemahkan**.

![Tampilan Awal](screenshots/tampilan-awal.png)

### 2. Pencarian Arti Kata
Pengguna mengetik kata bahasa Inggris pada kolom **Kata**, lalu menekan tombol **Terjemahkan** (atau tombol Enter). Arti dalam bahasa Indonesia muncul pada kolom **Terjemahan**. Input tidak peka huruf besar/kecil dan spasi di awal/akhir diabaikan.

![Hasil Terjemahan](screenshots/hasil-terjemahan.png)

### 3. Penggunaan `java.util.HashMap`
Seluruh data kosakata disimpan dalam `HashMap<String, String>` dengan *key* berupa kata Inggris dan *value* berupa terjemahan Indonesia. Pencarian memakai `get(key)` dengan kompleksitas rata-rata O(1).

### 4. Data Minimal 100 Kosakata
Kamus berisi **123 kosakata** (alam, keluarga, profesi, benda, makanan, warna, sifat, kata kerja, dan istilah komputer).

### 5. Penanganan Exception
Jika `get(k)` bernilai `null`, program melempar `KataTidakDitemukanException` (exception buatan sendiri) lalu menampilkan peringatan **"Kata tidak ada di kamus"**.

![Kata Tidak Ditemukan](screenshots/kata-tidak-ada.png)

Jika kolom kata kosong, program menampilkan peringatan agar pengguna mengisi kata terlebih dahulu.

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
