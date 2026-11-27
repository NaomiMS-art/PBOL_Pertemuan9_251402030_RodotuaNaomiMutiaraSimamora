# Galeri Hewan

Tugas Praktikum Pemrograman Berorientasi Objek Lanjutan - Pertemuan 9 (Menus, Mouse Events & Project Preparation)

- **Nama:** R. Naomi Mutiara Simamora
- **NIM:** 251402030
- **Program Studi:** Teknologi Informasi, Fakultas Ilmu Komputer dan Teknologi Informasi, Universitas Sumatera Utara

## Deskripsi

Aplikasi desktop berbasis Java Swing (`JFrame`) yang menampilkan tiga hewan (Anjing, Kucing, dan Hamster) beserta suaranya. Pengguna dapat berinteraksi melalui menu bar, mouse (hover dan klik pada gambar), dan tombol.

## Fitur

- **Frame**: judul "Galeri Hewan", ukuran 750 x 480 piksel, tampil di tengah layar, `BorderLayout`, dan Look and Feel bawaan sistem operasi.
- **Menu bar**:
  - File: *Sapa Semua Hewan*, separator, *Keluar*
  - Bantuan: *Cara Interaksi*
- **Kartu hewan**: tiga kartu dibuat dengan satu method (`buatKartuHewan`) yang dipanggil berulang. Gambar diubah ukurannya menjadi 190 x 190 piksel. Jika file gambar tidak ditemukan, tampil teks pengganti berlatar abu-abu.
- **Mouse event** pada gambar:
  - `mouseEntered`: border biru, teks suara biru dan ditambah tanda seru
  - `mouseExited`: kembali seperti semula
  - `mouseClicked`: dialog sapaan khusus tiap hewan
  - Kursor berubah menjadi tangan saat berada di atas gambar
- **Tombol "Sapa Mereka!"**: menampilkan dialog "Sapaan Terkirim".
- **Konfirmasi keluar**: tombol X dan menu *Keluar* memakai satu method (`konfirmasiKeluar`) dengan dialog Ya/Tidak.

## Improvisasi

- Ikon pada frame (memakai `dog.jpg`)
- Shortcut keyboard: `Ctrl+S` (Sapa Semua Hewan), `Ctrl+Q` (Keluar), `F1` (Cara Interaksi)
- Mnemonic menu: `Alt+F` (File) dan `Alt+B` (Bantuan)
- Popup menu klik kanan pada gambar hewan

## Struktur Folder

```
PBOL_Pertemuan9_251402030_Naomi/
├── GaleriHewan.java
├── dog.jpg
├── cat.jpg
├── hamster.jpg
└── README.md
```

## Cara Menjalankan

Pastikan JDK (versi 17 atau lebih baru) sudah terpasang, lalu jalankan dari folder project:

```
javac GaleriHewan.java
java GaleriHewan
```

Gambar `dog.jpg`, `cat.jpg`, dan `hamster.jpg` harus berada di folder yang sama dengan tempat perintah `java` dijalankan.