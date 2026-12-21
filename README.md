# Character Manager — TP8 (Java Visual SIH-6406)

## Deskripsi Project

Character Manager merupakan program berbasis Java yang digunakan untuk membuat dan mengelola data karakter. Pada tugas TP8 ini, program dikembangkan dari aplikasi berbasis console menjadi aplikasi berbasis Graphical User Interface (GUI) menggunakan Java Swing.

Pengembangan ini menambahkan class MainWindow untuk menampilkan daftar karakter secara dinamis serta statistik rata-rata level karakter.

## Fitur Program

1. Menampilkan jendela aplikasi menggunakan JFrame.
2. Menggunakan MainWindow sebagai tampilan utama aplikasi.
3. Menampilkan data karakter secara dinamis menggunakan perulangan.
4. Menggunakan JPanel untuk menampilkan kartu karakter.
5. Menggunakan JScrollPane untuk memudahkan melihat daftar karakter.
6. Menampilkan nama, tipe, level, HP, attack, dan mana karakter.
7. Menampilkan statistik rata-rata level karakter.
8. Menampilkan jumlah seluruh karakter.
9. Memperbarui tampilan berdasarkan data dari CharacterManager.
10. Menggunakan SwingUtilities.invokeLater() untuk menjalankan GUI.

## Teknologi yang Digunakan

- Bahasa pemrograman: Java
- JDK: 17
- Editor: Visual Studio Code
- Library GUI: Java Swing
- Konsep: OOP, MVC, Event-Driven Programming
- Layout: BorderLayout dan BoxLayout

## Screenshot Output Program

### 1. Screenshot Sebelum Perubahan Data

Screenshot berikut menunjukkan tampilan MainWindow dengan lima karakter, yaitu Arthur, Merlin, Robin, Lancelot, dan Luna. Statistik rata-rata level yang ditampilkan adalah 3.00.

Simpan screenshot dengan nama `tp8_sebelum.png`.

![alt text](Screenshot/tp8_sebelum.png)

### 2. Screenshot Sesudah Perubahan Data

Screenshot berikut menunjukkan tampilan MainWindow setelah penambahan karakter Thor dengan tipe WARRIOR dan level 10. Jumlah karakter menjadi enam dan rata-rata level berubah menjadi 4.17.

Simpan screenshot dengan nama `tp8_sesudah.png`.

![alt text](Screenshot/tp8_sesudah.png)

## Analisis Aliran Data dan MVC

Pada project ini, Main.java bertugas membuat objek CharacterManager dan menambahkan data karakter. Setelah itu, Main.java memberikan objek CharacterManager kepada MainWindow melalui constructor.

MainWindow mengambil data karakter menggunakan method getAllCharacters() dari CharacterManager. Data tersebut kemudian ditampilkan secara dinamis menggunakan perulangan dan komponen JLabel di dalam JPanel.

CharacterManager berperan sebagai pengelola data atau bagian Model, sedangkan MainWindow berperan sebagai View yang menampilkan informasi kepada pengguna. Main.java mengatur proses pembuatan objek dan menghubungkan Model dengan View.

Dengan pembagian tersebut, pengelolaan data dan tampilan aplikasi menjadi lebih terorganisasi sesuai prinsip MVC.

## Karakter Baru

1. Lancelot — WARRIOR, Level 4. Dipilih sebagai karakter petarung dengan level lebih tinggi.
2. Luna — MAGE, Level 5. Dipilih sebagai karakter penyihir dengan level tertinggi pada pengujian awal.
3. Thor — WARRIOR, Level 10. Ditambahkan pada pengujian kedua untuk membuktikan perubahan statistik.

## Struktur Folder Project

```text
CharacterManager/
│
├── src/
│   └── com/
│       └── unpri/
│           └── charactermanager/
│               ├── Main.java
│               │
│               ├── model/
│               │   ├── Character.java
│               │   ├── CharacterType.java
│               │   └── CharacterManager.java
│               │
│               └── view/
│                   └── MainWindow.java
│
├── Screenshot/
│   ├── tp8_sebelum.png
│   └── tp8_sesudah.png
│
└── README.md
```

## Identitas Mahasiswa

- Nama: Nazwa Haqqi Nasution
- NIM: 253303621233
- Tugas: TP8 - Character Manager Sprint #3

## Google Docs - Bagian D

Link Google Docs Analisis GUI dan MVC:

https://docs.google.com/document/d/19TSlvhAPyMLOyL_S2dW_oTKm3iwf0XpU/edit?usp=sharing&ouid=105729337920230998544&rtpof=true&sd=true

## Kesimpulan

Melalui tugas TP8 ini, saya mempelajari cara mengembangkan aplikasi Java dari program console menjadi aplikasi GUI menggunakan Java Swing. Saya juga memahami penggunaan JFrame, JPanel, JLabel, JScrollPane, dan layout manager.

Selain itu, saya mempelajari konsep event-driven programming, penggunaan SwingUtilities.invokeLater(), serta hubungan antara Main, CharacterManager, dan MainWindow dalam penerapan prinsip MVC.

Dengan adanya tampilan data dinamis dan statistik rata-rata level, aplikasi Character Manager menjadi lebih interaktif dan mudah digunakan.