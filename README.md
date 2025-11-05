# AplikasiPenghitungKata
Tugas 5 - M. Aldi Ripandi (2210010610)

# Aplikasi Penghitung Kata — Java Swing (JFrame)

Aplikasi desktop sederhana untuk menganalisis teks: menghitung jumlah **kata**, **karakter**, **kalimat**, **paragraf**, melakukan **pencarian kata**, mendukung **perhitungan realtime**, serta **menyimpan hasil** ke file.

---

## Fitur Utama

* **Hitung**: Kata, karakter, kalimat, paragraf
* **Realtime**: Perhitungan otomatis saat teks diketik (opsional)
* **Cari kata**: Temukan jumlah kemunculan kata tertentu
* **Simpan hasil**: Ekspor teks dan ringkasan hasil ke file `.txt`
* **UX**: Placeholder pada field pencarian

---

## Komponen & Struktur UI

* `JTextArea taInput` di dalam `JScrollPane spInput` untuk input teks
* Tombol: `btnHitung`, `btnCari`, `btnSimpan`
* `JCheckBox cbRealtime` untuk kalkulasi otomatis
* Label hasil: `lblKata`, `lblKarakter`, `lblKalimat`, `lblParagraf`, `lblJumlahTemuan`
* `JTextField tfCari` untuk kata yang dicari

---

## Cara Jalan (NetBeans, Java dengan Ant)

1. **Buat Project**

   * `File → New Project → Java with Ant → Java Application`
   * Nama contoh: `AplikasiPenghitungKata`
   * Boleh nonaktifkan “Create Main Class”

2. **Tambahkan JFrame Form**

   * `Right click project → New → JFrame Form`
   * Package: `com.aldi.kata`
   * Class name: `PenghitungKataFrame`

3. **Tempel Kode**

   * Buka `PenghitungKataFrame.java`
   * Ganti seluruh isi file dengan kode implementasi aplikasi (yang sudah kamu punya)

4. **Run**

   * `Clean and Build`
   * `Run Project`

---

## Cara Pakai

1. Ketik/Tempel teks pada area input.
2. Klik **Hitung** untuk menampilkan ringkasan:

   * Kata, Karakter, Kalimat, Paragraf
3. Centang **Hitung realtime** jika ingin hasil otomatis saat mengetik.
4. Untuk mencari kata:

   * Isi **kata yang dicari** → klik **Cari** → lihat **Temuan**
   * Aplikasi akan menyorot kemunculan pertama di teks.
5. Klik **Simpan ke File…** untuk menyimpan teks dan ringkasan hasil ke `.txt`.

---

## Detail Perhitungan

* **Kata**
  Dipecah dengan regex non-huruf/angka:
  `[^\\p{L}\\p{Nd}]+`
  Kemudian elemen kosong diabaikan.

* **Karakter (total)**
  `length()` dari string, termasuk spasi dan newline.

* **Kalimat**
  Split berdasarkan tanda akhir kalimat `. ! ?` atau jeda paragraf:
  `(?<=[.!?])\\s+ | \\n{2,}`
  Elemen kosong diabaikan.

* **Paragraf**
  Split berdasarkan baris kosong:
  `(\\r?\\n){2,}`
  Elemen kosong diabaikan.

* **Pencarian kata (Temuan)**
  Case-insensitive, seluruh kata:
  `\\b` + `Pattern.quote(kata)` + `\\b`

---

## Langkah Implementasi (Step by Step)

1. **Inisialisasi UI** pada `initComponents()`:

   * Buat `JTextArea` dengan `lineWrap = true` dan `wrapStyleWord = true`
   * Tambahkan tombol, checkbox, field pencarian, dan label hasil

2. **Placeholder untuk tfCari**:

   * Atur teks awal dan warna abu-abu
   * Tambahkan `FocusListener` untuk hapus/balikkan placeholder saat fokus/blur

3. **Logika Perhitungan**:

   * Buat fungsi:

     * `hitungKata(String)`
     * `hitungKarakter(String)`
     * `hitungKalimat(String)`
     * `hitungParagraf(String)`
     * `hitungKemunculanKata(String teks, String kata)`
   * Buat `tampilkanHasil(String teks)` untuk mengisi semua label

4. **Event Handling**:

   * **Hitung**: `btnHitung.addActionListener` → panggil `tampilkanHasil`
   * **Realtime**: `DocumentListener` pada `taInput` → jika `cbRealtime.isSelected()`, panggil `tampilkanHasil`
   * **Cari**: `btnCari.addActionListener` → hitung kemunculan + seleksi kemunculan pertama di `taInput`
   * **Simpan**: `btnSimpan.addActionListener` → `JFileChooser` → tulis teks + ringkasan ke UTF-8 `.txt`

5. **Main Thread**:

   * Jalankan frame pada EDT:

     ```java
     SwingUtilities.invokeLater(() -> new PenghitungKataFrame().setVisible(true));
     ```

---

## Contoh Alur Kerja

* Tempel paragraf panjang → centang **Hitung realtime** → hasil ter-update saat mengetik
* Ketik kata untuk dicari → klik **Cari** → lihat **Temuan** dan highlight
* Klik **Simpan ke File…** → pilih nama file → hasil dan teks tersimpan

---

## Troubleshooting

* **Hasil tidak berubah saat mengetik**
  Pastikan **Hitung realtime** dicentang. Jika tidak, klik **Hitung** secara manual.

* **Temuan = 0 padahal ada substring**
  Pencarian menggunakan batas kata `\\b`. Jika yang dicari bagian dari kata (substring), tidak dihitung. Ganti kueri atau ubah pola jika diperlukan.

* **File tidak tersimpan**
  Pastikan lokasi penyimpanan dapat ditulis dan nama file valid. Lihat pesan error jika ada.

---

## Lisensi

Bebas digunakan untuk pembelajaran dan tugas. Cantumkan kredit seperlunya.
