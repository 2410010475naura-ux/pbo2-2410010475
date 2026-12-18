# 📚 Dokumentasi Tugas Praktikum PBO

Repositori ini berisi kumpulan tugas, *screenshot*, dan laporan dari setiap pertemuan praktikum mata kuliah Pemrograman Berorientasi Objek.

---

## 📌 Pertemuan 1 (P01): Halo Java

Berikut adalah lampiran hasil eksekusi program (screenshot) untuk pertemuan pertama:

**1. Output Halo PBO**
![Output Halo PBO](Screenshot-P01/outputhalopbo.png)

**2. Output Kartu Mahasiswa**
![Output Kartu Mahasiswa](Screenshot-P01/output_kartumahasiswa.png)

**3. Bukti Commit**
![Output Commit](Screenshot-P01/output_commit.png)

---

## 📌 Pertemuan 2 (P02): Perpustakaan Mini

**📝 Laporan Praktikum:**
[Klik di sini untuk membaca Laporan Eksperimen P02](Screenshot-dan-Laporan-P02/EksperimenP02.txt)

**📸 Bukti Hasil Eksekusi Program (Screenshot):**
![Output Perpustakaan Mini](Screenshot-dan-Laporan-P02/output_perpustakanmini.png)

---

## 📌 Pertemuan 3 (P03): Komponen GUI

**📝 Laporan Praktikum (Pertanyaan Refleksi):**
G. Pertanyaan Refleksi
1.	Apa perbedaan top-level container, intermediate container, dan atomic component? Berikan masing-masing satu contoh.
Jawab : Top-level container adalah jendela utama yang memiliki bingkai dan judul, dengan contoh JFrame. Intermediate container adalah wadah yang digunakan untuk mengelompokkan komponen, dengan contoh JPanel. Atomic component adalah komponen yang berinteraksi secara langsung dengan pengguna, dengan contoh JTextField.
2.	Mengapa kedua JRadioButton perlu diberi properti buttonGroup yang sama?
Jawab : Kedua JRadioButton wajib diberi properti buttonGroup yang sama agar pengguna hanya dapat memilih salah satu opsi saja. Jika properti buttonGroup dikosongkan/berbeda, pengguna akan bisa memilih kedua opsi secara bersamaan.
3.	Kapan Anda memilih JComboBox dibandingkan JRadioButton?
Jawab : JComboBox dipilih ketika terdapat banyak pilihan, sedangkan JRadioButton dipilih ketika pilihannya sedikit.
4.	Mengapa kode di dalam initComponents() tidak boleh diedit langsung, dan di mana kode tambahan seharusnya ditulis?
Jawab : Kode di dalam initComponents() tidak boleh diedit manual karena konten di dalam method tersebut merupakan blok abu-abu yang selalu dibuat ulang secara otomatis oleh Form Editor di NetBeans berdasarkan rancangan pada tab Design. Kode tambahan seharusnya ditulis di dalam konstruktor, setelah initComponents() dan di luar blok abu-abu tersebut.
5.	Mengapa FlatLightLaf.setup() harus dipanggil sebelum form dibuat?
Jawab : FlatLightLaf.setup() harus dipanggil sebelum form dibuat untuk mengaktifkan dan menerapkan library tema FlatLaf pada komponen antarmuka. Jika tidak dipanggil/dipanggil terlambat, form akan ditampilkan menggunakan tema bawaan Swing yang terlihat kuno.

**📸 Bukti Hasil Eksekusi Program (Screenshot):**

**1. Desain Form**
![Desain Form](Screenshot-dan-Laporan-P03/design_P03.png)

**2. Output Mode Terang**
![Output Mode Terang](Screenshot-dan-Laporan-P03/mode_terang.png)

**3. Output Mode Gelap**
![Output Mode Gelap](Screenshot-dan-Laporan-P03/mode_gelap.png)

---

## 📌 Pertemuan 4 (P04): Form Lanjutan & Saling Menilai 

**📝 Laporan & Refleksi:**
**Eksperimen P04:** 
* Eksperimen Praktikum 2: Galeri Layout Manager
1. Pada flowPanel, ubah Alignment layout menjadi Center, lalu kecilkan jendela. Apa yang berubah? Baris mana di initComponents() yang ikut berubah?
Jawab: Saat jendela layarnya dikecilkan, deretan tombol yang awalnya memanjang akan turun ke baris bawahnya, dan posisinya akan tetap merapat di tengah-tengah panel. Pada kode initComponents(), nilai parameter pengaturan layout-nya ikut berubah menjadi java.awt.FlowLayout.CENTER.   
2. Pada gridPanel, ubah Rows menjadi 0 dan Columns menjadi 2. Berapa baris yang terbentuk dan mengapa?
Jawab: Akan terbentuk 5 baris. Pada GridLayout, jika rows diatur menjadi 0, jumlah baris akan diatur secara otomatis tak terbatas menyesuaikan jumlah komponen. Karena terdapat 9 tombol dan kolomnya dibatasi maksimal 2, maka 9 dibagi 2 sama dengan 4,5 (dibulatkan keatas berarti jadi 5 baris).   
3. Pada boxPanel, isi properti maximumSize keempat tombol dengan lebar 32767 dan tinggi sama dengan tinggi tombol. Bagaimana lebar tombol berubah? Tambahkan juga Vertical Strut dari kategori Swing Fillers di antara tombol.
Jawab: Lebar keempat tombol tersebut akan merenggang secara maksimal memenuhi seluruh ruang kosong di panel dari ujung kiri ke kanan. Saat ditambahkan Vertical Strut, akan muncul jarak spasi vertical di antara tombol-tombol tersebut yang ukurannya tetap.   

* Eksperimen Praktikum 4: Form Biodata. 
1. Ubah Weight X pada namaField menjadi 0.0, lalu lebarkan jendela. Apa yang terjadi pada isian?
Jawab: Saat jendela dilebarkan, ukuran kotak isian/text field-nya akan kaku dan tidak ikut memanjang ke sebelah kanan saat jendelanya ditarik pengguna.   
2. Ubah Direction formPanel di dalam isiPanel dari North menjadi Center, lalu tinggikan jendela. Apa perbedaannya?
Jawab: Saat jendela ditarik memanjang ke bawah/ditinggikan, keseluruhan form isian tidak akan menempel rapi di bagian atas layar lagi. Formnya justru jadi renggang, mengambang, dan turun ke tengah-tengah jendela yang kosong.   
3. Hapus baris setMinimumSize (getSize()) di konstruktor, lalu kecilkan jendela sekecil mungkin. Bagian mana yang rusak lebih dulu?
Jawab: Jendela aplikasi menjadi bisa diciutkan/dikecilkan sekecil-kecilnya sampai habis. Bagian komponen yang akan rusak atau terpotong lebih dulu adalah komponen yang berada di pinggir batas kanan/isiannya dan bagian bawah seperti tombol panelnya.

* **Pertanyaan Refleksi P04:**

1. Mengapa Null Layout dan Absolute Layout sebaiknya dihindari?
Jawab: Keduanya harus dihindari karena menggunakan posisi piksel yang tetap, sehingga tampilan form tidak bisa menyesuaikan saat ukuran jendelanya diubah dan teksnya dapat terpotong pada skala layar yang berbeda. Selain itu, Absolute Layout membutuhkan library tambahan dari NetBeans sehingga aplikasinya akan sulit dijalankan jika dipindah ke komputer lain.   
2. Jelaskan perbedaan perilaku FlowLayout dan GridLayout saat jendela dilebarkan.
Jawab: Pada FlowLayout, ukuran komponen tetap dipertahankan sebesar ukuran aslinya, dan komponen hanya akan bergeser mengikuti ruang/akan pindah ke baris bawah jika ruang ke sampingnya tidak muat. Sedangkan pada GridLayout, semua sel/kolom akan dipaksa membagi ruang biar sama besar, sehingga jika jendela dilebarkan, semua komponen termasuk labelnya akan ikut melebar secara merata dan membuat tampilannya menjadi sangat berantakan atau terdorong jauh.   
3. Apa fungsi Weight X dan Fill pada constraint GridBagLayout?
Jawab:   Weight X, fungsinya untuk mengatur pembagian sisa lebar ruang pada baris. Kalo Fill fungsinya untuk mengatur apakah komponen harus membesar memenuhi seluruh area selnya. Misal jika disetel Horizontal, komponen akan memanjang ke samping kiri-kanan memenuhi sel.  
4. Mengapa formPanel dibungkus isiPanel dan diletakkan di North?
Jawab: Agar susunan baris isian form seperti Text Field dan Labelnya tetap rapi menempel di bagian atas layar saat pengguna menarik/meninggikan ukuran jendela ke bawah. Sifat BorderLayout.NORTH akan mempertahankan tinggi komponen sesuai aslinya, sehingga bagian yang kosong akan jatuh ke area tengah (Center).   
5. Sebutkan dua prinsip desain yang Anda terapkan pada Form Anggota Perpustakaan dan tunjukkan buktinya.
Jawab:   Prinsip Kedekatan: Isian form yang saling berkaitan dikelompokkan dan diberi judul bagian. Buktinya: Form dibagi menjadi kelompok "DATA DIRI" dan "KONTAK" dengan jarak (Insets) atas yang lebih besar sebagai pemisah.   Prinsip Keselarasan: Komponen sejajar sehingga mudah dibaca. Buktinya: Semua label berada di kiri dan kotak isian berada di kanan membentuk garis lurus yang rapi dari atas ke bawah berkat pengaturan koordinat di GridBagLayout.
(Opsional/tambahan: Prinsip Urutan yang Wajar, dibuktikan dengan diletakkannya tombol utama "Daftar" di sudut kanan bawah).  

**Deklarasi Penggunaan AI:**
Saya menggunakan alat AI (Google Gemini & chatgpt) sebagai asisten untuk membantu memahami pesan error pada kode program Java dan membantu merapikan komponen yang terlihat salah, serta untuk merapikan struktur dan format markdown pada dokumentasi file `README.md` ini.

**🎨 Sketsa & Rancangan:**
**1. Sketsa**
![Sketsa P04](Screenshot-dan-Laporan-P04/sketsa.jpeg)

**2. Tabel Rancangan**
| Bagian | Panel | Layout |
| :--- | :--- | :--- |
| Jendela | JFrame | BorderLayout |
| Header | headerPanel | BoxLayout, Y Axis |
| Isi form | isiPanel / formPanel | BorderLayout / GridBagLayout |
| Tombol | tombolPanel | FlowLayout, Right |

**📋 Tabel Penilaian / Saling Menilai (dinilai oleh Nuriatun Syalma):**
![Tabel Penilaian P04](Screenshot-dan-Laporan-P04/tabel_penilaian.jpg)

**📸 Bukti Hasil Eksekusi Program (Screenshot):**

**1. Desain Form P04**
![Desain P04](Screenshot-dan-Laporan-P04/design_P04.png)

**2. Form Ukuran Awal**
![Form Ukuran Awal](Screenshot-dan-Laporan-P04/form_ukuranAwal.png)

**3. Form Saat Dilebarkan**
![Form Dilebarkan](Screenshot-dan-Laporan-P04/form_dilebarkan.png)

---

## 📌 Pertemuan 5 (P05): Event Handling

**📝 Laporan Praktikum:**
===== PRAKTIKUM 3: KONVERSI SUHU ======
1. Hapus pemeriksaan if (evt.getStateChange() == ItemEvent.SELECTED) dan tambahkan System.out.println("item berubah"); di dalam event handler. Berapa kali pesan tercetak setiap pilihan diganti?
Jawab: Pesan tercetak 2 kali setiap kali pilihan diganti. Hal ini terjadi karena event itemStateChanged dipicu dua kali: pertama untuk status melepas/membatalkan pilihan lama (DESELECTED) dan kedua untuk status memilih pilihan baru (SELECTED).

2. Di jendela Properties bagian Events, kosongkan event keyReleased pada celsiusField, lalu buat event keyPressed yang memanggil konversi(). Mengapa hasil yang tampil terlambat satu karakter?
Jawab: Event keyPressed dipicu SEBELUM karakter baru selesai dimasukkan ke dalam komponen JTextField. Karenanya, saat method celsiusField.getText() dipanggil, teks yang terbaca masih berupa teks lama. Sebaliknya, event keyReleased dipicu SETELAH karakter baru selesai dimasukkan sehingga pembacaan teks menjadi pas dan akurat.

3. Hapus blok try dan catch di method konversi, lalu ketik huruf pada isian. Apa yang muncul di jendela Output?
Jawab:
Di jendela Output akan muncul pesan kesalahan (exception) berupa java.lang.NumberFormatException. Hal ini terjadi karena method Double.parseDouble() tidak dapat mengonversi karakter huruf menjadi tipe data numerik double.

===== PRAKTIKUM 4: KALKULATOR SEDERHANA =====
1. Buat event actionPerformed untuk kaliButton melalui Events tanpa menghapus lambda di konstruktor, lalu tambahkan System.out.println("kali"); di kedua tempat. Berapa kali pesan tercetak? Mengapa satu tombol sebaiknya hanya memakai satu cara?
Jawab: Pesan tercetak 2 kali untuk setiap satu kali klik. Hal ini terjadi karena tombol mendaftarkan dua listener sekaligus (dari GUI Builder dan satu dari Lambda di konstruktor). Satu tombol sebaiknya hanya menggunakan satu cara agar actionnya tidak berjalan ganda (duplicate execution) yang dapat menyebabkan bug perhitungan berulang.

2. Tambahkan tombol untuk sisa bagi (modulus). Apa saja yang diubah di tab Design dan di tab Source?
Jawaban:
- Tab Design: Ubah GridLayout pada operatorPanel dari 4 kolom menjadi 5 kolom (GridLayout 1 baris 5 kolom), lalu tambahkan satu JButton baru dengan teks '%' dan beri nama variabel modulusButton.
- Tab Source:
  a. Daftarkan event untuk modulusButton di konstruktor:
        modulusButton.addActionListener(e -> hitung('%'));
  b. Di method hitung(char operator), tambahkan penanganan pembagian nol:
        if ((operator == '/' || operator == '%') && b == 0)
  c. Di dalam ekspresi switch (operator), tambahkan cabang kasus:
        case '%' -> a % b;

3. Tekan tombol Hapus. Mengapa kursor langsung berada di isian pertama?
Jawab: Karena di dalam method hapus(), terdapat baris perintah angka1Field.requestFocusInWindow(); yang secara eksplisit mengembalikan fokus kursor aktif kembali ke kotak input pertama (angka1Field).

**Deklarasi Penggunaan AI:**
Saya menggunakan alat AI (Google Gemini) sebagai asisten untuk membantu memahami konsep event handler, menangani pesan error/typo pada kode Java, serta membantu merapikan penulisan struktur dan format markdown pada dokumentasi file `README.md` ini.

**📋 Tabel Pengamatan Praktikum (Pengamat Event)**

| No | Tindakan | Event yang tercatat |
| :--- | :--- | :--- |
| 1 | Arahkan kursor ke tombol, lalu jauhkan | `MouseEvent` kursor masuk ke tombol, kursor keluar dari tombol |
| 2 | Klik tombol Klik saya | `MouseEvent` kursor masuk ke tombol, `ActionEvent` tombol diklik, kursor keluar dari tombol |
| 3 | Centang lalu hapus centang Aktifkan fitur | `ItemEvent` kotak dicentang, kotak tidak dicentang |
| 4 | Ganti pilihan dari Pagi menjadi Malam | `ItemEvent` memilih Malam |
| 5 | Klik isian, lalu ketik kata "abc" | `FocusEvent` isian mendapat fokus, `KeyEvent` mengetik huruf a, mengetik huruf b, mengetik huruf c |
| 6 | Klik tombol setelah mengetik di isian | `FocusEvent` isian kehilangan fokus, `MouseEvent` kursor masuk ke tombol, `ActionEvent` tombol diklik |

**🗺️ Peta Event Form Anggota Perpustakaan:**

| Komponen | Menu Events | Aksi |
| :--- | :--- | :--- |
| Kotak centang setuju (`setujuCheck`) | Item -> itemStateChanged | Tombol Daftar hanya aktif jika dicentang |
| Tombol Batal (`batalButton`) | Action -> actionPerformed | Kosongkan semua isian dan kembalikan fokus ke NPM |
| Tombol Daftar (`daftarButton`) | Action -> actionPerformed | Tampilkan ringkasan data dengan JOptionPane |
| Isian NPM (`npmField`) | Key -> keyReleased | Label kecil menampilkan jumlah digit NPM |
| Form (`FormAnggotaPerpustakaan` di Navigator) | Window -> windowClosing | Minta konfirmasi sebelum aplikasi ditutup |

**📸 Bukti Hasil Eksekusi Program (Screenshot):**

**1. Properties Events Tombol Daftar**
![Properties Events Tombol Daftar](Screenshot-dan-Laporan-P05/events_daftar.png)

**2. Dialog Ringkasan Data**
![Dialog Ringkasan](Screenshot-dan-Laporan-P05/layardialog_ringkasan.png)

**3. Dialog Konfirmasi Keluar**
![Dialog Konfirmasi Keluar](Screenshot-dan-Laporan-P05/layardialog_keluar.png)

---

## 📌 Pertemuan 6 (P06): Validasi Input

**📸 Bukti Hasil Eksekusi Program (Screenshot):**

**1. Layar Form dengan Pesan Kesalahan**
![Pesan Kesalahan](Screenshot-dan-Laporan-P06/pesan_kesalahan.png)

**2. Jendela Navigator**
![Jendela Navigator](Screenshot-dan-Laporan-P06/jendelanavigator.png)

**📝 Eksperimen:**
1. Ketik huruf pada isian NPM. Apa yang terjadi dan baris mana di npmFieldKeyTyped yang menyebabkannya?
- Jawaban: Huruf yang diketik tidak akan muncul atau masuk ke dalam kolom NPM (diabaikan). Baris kode yang menyebabkannya adalah `evt.consume();` di dalam method `npmFieldKeyTyped`, yang dipicu oleh kondisi jika karakter yang dimasukkan bukan digit angka (`!Character.isDigit(evt.getKeyChar())`) atau jika panjang teks sudah mencapai batas maksimal 10 digit.
2. Isi email dengan siti@, lalu tekan Tab. Kapan pesan kesalahan muncul?
- Jawaban: Pesan kesalahan (beserta garis merah) langsung muncul pada event `focusLost` ketika pengguna selesai mengetik dan berpindah fokus (menekan tombol Tab atau mengklik area lain) keluar dari kolom email, selama isi teks tidak kosong.

3. Klik isian Nama tanpa mengetik, lalu tekan Tab. Mengapa tidak ada pesan kesalahan?
- Jawaban: Karena pemeriksaan langsung (*immediate feedback*) menggunakan *event* `focusLost` diberi pengecekan kondisi `!textField.getText().isBlank()`. Kolom yang kosong dilewati saat pindah isian agar pengguna tidak langsung diteror pesan merah sebelum selesai mengisi form; isian kosong baru akan diperiksa secara menyeluruh saat tombol "Daftar" diklik.

4. Centang persetujuan, lalu klik Daftar dengan form kosong. Isian mana yang mendapat fokus?
- Jawaban: Isian pertama yang mengalami kesalahan validasi, yaitu kolom **NPM** (`npmField`), karena method `salah.get(0).requestFocusInWindow()` mengarahkan kursor otomatis ke elemen pertama di dalam daftar antrean kesalahan.

5. Tekan tombol Alt bersama huruf N. Isian mana yang mendapat fokus, dan properti apa yang mengaturnya?
- Jawaban: Fokus berpindah ke kolom **Nama Lengkap** (`namaLengkapField`). Properti yang mengaturnya adalah `displayedMnemonic` yang diset bernilai `'N'` pada label `namaLengkapLabel` yang dihubungkan dengan properti `labelFor`.

6. Isi beberapa isian, lalu klik Batal dan pilih No. Apakah data tetap ada?
- Jawaban: Ya, data tetap ada dan tidak terhapus. Kondisi `if (jawab != JOptionPane.YES_OPTION) return;` memastikan bahwa proses pengosongan form dibatalkan apabila pengguna memilih tombol 'No' pada dialog konfirmasi.

**📝 Tabel per-review:**

Nama peninjau: Nuriatun Syalma  Nama pemilik form: Naura Aulia Jahirah

## Evaluasi Heuristik

| No | Heuristik | Temuan | Skor 0-4 | Saran |
|----|-----------|--------|----------|-------|
| 1 | Visibilitas status sistem | Saat tombol "Daftar" diklik, muncul dialog "Pendaftaran berhasil" sehingga pengguna tahu data masuk. Ketika tombol "Daftar" diklik dengan isian form kosong, muncul informasi jumlah isian yang harus diisi, atau statusnya. | 0 | Pertahankan informasi status sistem agar pengguna tetap mengetahui hasil dari setiap tindakan. |
| 2 | Kesesuaian dengan dunia nyata | Label dan tombol seperti "Daftar" dan "Batal" menggunakan bahasa yang mudah dipahami dan sesuai dengan kebiasaan pengguna. | 0 | Pertahankan penggunaan bahasa yang sederhana dan mudah dimengerti. |
| 3 | Kendali dan kebebasan pengguna | Tombol "Batal" sudah dilengkapi konfirmasi agar data tidak hilang secara tidak sengaja. Akan tetapi, setelah pengguna memilih "No" pada dialog konfirmasi, fokus kursor tidak otomatis kembali ke kolom isian, sehingga pengguna harus klik manual memakai mouse. | 2 | Kembalikan fokus kursor secara otomatis ke kolom yang terakhir aktif menggunakan kode `requestFocusInWindow()`. |
| 4 | Konsistensi dan standar | Ikon pada dua dialog konfirmasi tampak berbeda (konfirmasi keluar memakai ikon tanda tanya, sedangkan konfirmasi hapus memakai ikon peringatan) meskipun judulnya sama-sama "Konfirmasi". Selain itu, penulisan label "Program Studi" di form berbeda dengan di ringkasan sukses. | 1 | Samakan gaya ikon dialog konfirmasi yang sejenis dan rapikan penulisan label agar konsisten dari awal hingga akhir. |
| 5 | Pencegahan kesalahan | Validasi input tidak berjalan, karena kolom isian nama masih bisa diisi angka. | 2 | Tambahkan validasi pada kolom Nama agar hanya menerima huruf dan spasi, sehingga angka tidak bisa dimasukkan. Pastikan validasi berjalan sebelum data disimpan. |
| 6 | Mengenali, bukan mengingat | Label dan petunjuk pengisian terlihat jelas sehingga pengguna dapat mengetahui informasi yang perlu dimasukkan tanpa harus mengingat aturan pengisian. | 0 | Pertahankan petunjuk pengisian agar tetap mudah ditemukan dan dipahami. |
| 7 | Fleksibilitas dan efisiensi | Navigasi menggunakan tombol Tab dan tombol keyboard lainnya berjalan dengan baik sehingga pengguna dapat mengisi form dengan lebih praktis. | 0 | Pertahankan fungsi navigasi keyboard agar proses pengisian tetap efisien. |
| 8 | Desain estetis dan minimalis | Tampilan form terlihat rapi, mudah dibaca, dan memiliki jarak antarkomponen yang sesuai. Tidak ditemukan tulisan bertumpuk atau terpotong. | 0 | Pertahankan tata letak dan tampilan form agar tetap nyaman digunakan. |
| 9 | Membantu memperbaiki kesalahan | Pesan kesalahan ditampilkan dengan jelas dan membantu pengguna mengetahui kesalahan serta cara memperbaiki input yang tidak sesuai. | 0 | Pertahankan pesan kesalahan yang informatif agar pengguna mudah memperbaiki kesalahan pengisian. |
| 10 | Bantuan dan dokumentasi | Form menyediakan petunjuk pengisian melalui label atau tooltip sehingga pengguna dapat memahami aturan pengisian dengan lebih mudah. | 0 | Pertahankan petunjuk dan tooltip agar pengguna tetap terbantu saat mengisi form. |

## Tindak Lanjut Peer Review

| No | Temuan dari Teman | Perbaikan yang Dilakukan | Commit |
|----|-------------------|--------------------------|--------|
| 3 | Setelah memilih "No" pada dialog konfirmasi tombol "Batal", fokus kursor tidak kembali ke kolom isian sehingga pengguna harus klik manual. | Menambahkan `requestFocusInWindow()` agar fokus otomatis kembali ke kolom isian yang terakhir aktif setelah dialog konfirmasi ditutup. | `<hash commit>` |
| 4 | Ikon dialog konfirmasi tidak seragam (tanda tanya vs peringatan) dan penulisan label "Program Studi" di form berbeda dengan di ringkasan sukses. | Menyamakan ikon pada semua dialog konfirmasi dan menyeragamkan penulisan label "Program Studi" di form dan ringkasan. | `<hash commit>` |
| 5 | Kolom Nama masih bisa diisi angka karena validasi input tidak berjalan. | Menambahkan validasi pada kolom Nama agar hanya menerima huruf dan spasi, dan memastikan validasi dijalankan sebelum data disimpan. | `<hash commit>` |

**📝 Deklarasi Penggunaan AI:**
- Alat AI yang dipakai: Gemini (Google)- Keperluan: Membantu proses debugging error pada kode Java Swing (FlatLaf), merapikan struktur method validasi, serta menyusun format jawaban eksperimen praktikum.

---

## 📌 Pertemuan 7 (P07): Tabel, Menu, dan Mini Proyek GUI 

**📝 Eksperimen Praktikum 5 Tabel dan Menu**
1. Di KontakTableModel, jadikan baris fireTableRowsInserted(baris, baris); sebagai komentar, lalu tambah kontak baru. Apakah tabel langsung berubah?
Jawaban: Tabel tidak akan langsung berubah. Meskipun data sudah bertambah di dalam ArrayList pada model, JTable di layar tidak memperbarui tampilannya karena kehilangan perintah pemberitahuan (trigger) dari fireTableRowsInserted.

2. Di method barisTerpilih, ganti isinya menjadi return kontakTable.getSelectedRow();. Cari kata "ah", pilih Ahmad Fauzi, lalu klik Hapus dan pilih No. Nama siapa yang muncul di dialog konfirmasi?
Jawaban: Nama yang muncul akan salah (kemungkinan nama pada baris pertama di data awal). Method getSelectedRow() hanya mengambil indeks baris berdasarkan tampilan yang sedang di-filter. Agar sesuai dengan data asli saat difilter, wajib menggunakan convertRowIndexToModel().

3. Di konstruktor DialogKontak, ubah super(pemilik, judul, true) menjadi false. Saat dialog terbuka, coba klik jendela utama. Apa yang terjadi pada kontak yang ditambahkan?
Jawaban: Jendela utama bisa diklik kembali meskipun dialog masih terbuka. Mengubah parameter modal menjadi false membuat dialog menjadi modeless. Akibatnya, alur program tidak berhenti menunggu dialog ditutup, mengembalikan nilai null, dan gagal menambahkan kontak dengan benar.

4. Tekan Ctrl+N, Ctrl+E, dan Ctrl+D. Mengapa Ctrl+E dan Ctrl+D tidak bekerja saat tidak ada baris yang dipilih?
Jawaban: Karena tombol/menu Ubah (Ctrl+E) dan Hapus (Ctrl+D) dalam kondisi non-aktif (disabled). Pada method perbaruiTombol(), terdapat validasi yang menonaktifkan tombol-tombol tersebut jika getSelectedRow() < 0 (tidak ada baris yang diklik).

5. Di tab Design, ubah accelerator hapusItem menjadi tombol Delete tanpa Ctrl. Baris apa yang berubah di initComponents()?
Jawaban: Baris deklarasi tombol pintas (accelerator) pada hapusItem akan berubah. Kodenya di dalam initComponents() berubah dengan menghilangkan atribut Ctrl (InputEvent.CTRL_DOWN_MASK), menjadi seperti ini: hapusItem.setAccelerator(javax.swing.KeyStroke.getKeyStroke(java.awt.event.KeyEvent.VK_DELETE, 0));.

6. Ubah deklarasi atribut menjadi private KontakTableModel model; lalu isi model = new KontakTableModel(); setelah initComponents(). Jalankan. Pesan error apa yang muncul dan mengapa?
Jawaban: Muncul pesan error NullPointerException. Hal ini terjadi karena di dalam method initComponents(), NetBeans mencoba memasang model ke dalam tabel (kontakTable.setModel(model);). Jika objek model baru diinisialisasi setelah initComponents(), maka saat tabel mencoba memanggilnya, variabel model tersebut masih bernilai null.

**📝 Tautan video demo mini proyek Katalog Buku Perpustakaan:** https://drive.google.com/file/d/1QGF4AavfQbAfWns7EqE9zYJkBQtDWkaO/view?usp=drivesdk

**📝 Deklarasi Penggunaan AI:**
Dalam pengerjaan proyek ini, saya menggunakan bantuan AI (Gemini) sebatas sebagai rekan diskusi untuk membantu debugging error, memahami pesan kesalahan, dan merapikan dokumentasi. Seluruh logika inti, penyusunan antarmuka (GUI), dan penyelesaian akhir proyek tetap murni merupakan hasil pemahaman dan pengerjaan saya sendiri.

---

## 📌 Pertemuan 10 (P10): MVC & DAO (SiPerpus)

**📝 Eksperimen Praktikum 6**
1. Ubah baris pembuatan DAO di `AplikasiBuku` dari `BukuDaoMemori.denganContoh()` menjadi `new BukuDaoMemori()`, lalu jalankan aplikasi. Apa yang tampil, dan kelas mana saja yang perlu diubah?
Jawaban: Saat aplikasi dijalankan, tabel buku tampil **kosong** (0 baris) dan label status di bagian bawah menampilkan keterangan `"Menampilkan 0 buku"`. Kelas yang diubah hanya kelas `AplikasiBuku` (pada bagian inisialisasi objek `dao`). Kelas lain seperti `PanelBuku`, `BukuController`, dan `BukuTableModel` tidak perlu diubah karena ketergantungan datanya sudah dipisahkan melalui interface `BukuDao`.

2. Coba tambahkan buku dengan kode `PBO-001` yang sudah ada. Bagaimana aplikasi merespons, dan bagaimana kondisi isian dialog setelah pesan kesalahan ditutup?
Jawaban: Aplikasi menampilkan dialog pesan kesalahan (*error*) bahwa kode `PBO-001` sudah dipakai oleh buku lain. Kondisi isian dialog setelah pesan kesalahan ditutup, dialog Tambah Buku otomatis terbuka kembali dengan seluruh data isian sebelumnya tetap utuh (tidak terhapus), sehingga pengguna cukup memperbaiki bagian kode buku saja tanpa harus mengetik ulang judul, penulis, tahun terbit, dan stok.

3. Andaikan pemanggilan `dao.hapus` dipindah ke `PanelBuku`. Kelas apa yang harus diimpor `PanelBuku`, dan mengapa itu melanggar pola MVC?
Jawaban: Kelas yang harus diimpor `id.ac.uniska.pbo2.siperpus.dao.BukuDao` (serta memerlukan referensi objek `BukuDao` di dalam kelas `PanelBuku`). Alasan melanggar MVC adalah karena dalam arsitektur MVC, kelas View (`PanelBuku`) hanya bertugas menyusun komponen antarmuka dan menampilkan data, tanpa boleh mengetahui cara penyimpanan atau manipulasi data secara langsung. Jika `PanelBuku` memanggil `dao.hapus()`, tampilan menjadi terikat erat (*tightly coupled*) dengan lapisan akses data dan mengabaikan peran `BukuController` sebagai penghubung antara View dan Model/DAO.

4. Andaikan pada interface `BukuDao` ditambahkan satu method baru, misalnya `List<Buku> stokHabis();`. Kelas mana yang langsung gagal dikompilasi dan mengapa?
Jawaban: Kelas yang gagal dikompilasi:`BukuDaoMemori`. Karena `BukuDaoMemori` mengimplementasikan (`implements`) interface `BukuDao`, kelas tersebut wajib memberikan implementasi (*override*) untuk seluruh method abstrak yang dideklarasikan di dalam `BukuDao`.

5. Andaikan diminta menambah tombol `Cetak` ke `tombolPanel` pada `PanelBuku` tanpa membuat event di GUI Builder. Kelas mana saja yang perlu diubah, dan mengapa penanganan kliknya diletakkan di sana bukan di `PanelBuku`?
Jawaban: Kelas yang diubah: `PanelBuku` (menambahkan tombol ke desain dan menyediakan *getter* seperti `public JButton getCetakButton()`) serta **`BukuController`** (mendaftarkan `addActionListener` pada tombol tersebut dan menulis logika pencetakannya). Alasan penempatan: `PanelBuku` bertindak sebagai View yang bersifat pasif. Seluruh penanganan aksi pengguna (*event handling*) dan alur logika bisnis dipusatkan di `BukuController` agar pemisahan tanggung jawab pada arsitektur MVC tetap terjaga.

**📝 Deklarasi Penggunaan AI:**
Dalam pengerjaan tugas Praktikum Pemrograman Berorientasi Objek 2 (Pertemuan 10: MVC & DAO - SiPerpus) ini, saya menggunakan bantuan kecerdasan buatan (**Google Gemini**) sebagai pendamping belajar (*coding assistant*). 
Adapun cakupan bantuan AI yang digunakan meliputi:
1. Membantu memperbaiki kesalahan sintaks (*typo*) hasil penyalinan kode dari modul praktikum serta menyesuaikan penempatan struktur komponen di NetBeans GUI Builder (`PanelBuku`, `DialogBuku`, dan `JendelaBuku`).
2. Membantu memecahkan kendala teknis (*troubleshooting*) saat proses kompilasi dan pemuatan komponen kustom di GUI Builder.
3. Memberikan panduan pemahaman konsep arsitektur Model-View-Controller (MVC) dan Data Access Object (DAO) dalam menjawab pertanyaan analisis pada Eksperimen 6.
Seluruh struktur proyek, perancangan antarmuka (GUI), pengujian fungsionalitas aplikasi, serta pengunggahan ke repository GitHub dilakukan dan dipahami secara mandiri oleh saya.

---

## 📌 Pertemuan 11 (P11): Akses Database dengan JDBC (`p11-jdbc-dasar`)

**📸 Bukti Hasil Eksekusi Program CrudaAnggotaKonsol (Screenshot):**
<img width="275" height="337" alt="Screenshot 2026-12-03 175307" src="https://github.com/user-attachments/assets/58af05a4-603f-4fcb-85c1-82f2c6a28f7c" />

**📝 Analisis Latihan Mandiri (`CrudAnggotaKonsol`)**
- Coba juga menghapus anggota `2410010001`. Jelaskan mengapa MySQL menolaknya.
Jawaban: MySQL menolak penghapusan data anggota dengan NPM `2410010001` (`Siti Rahmah`, `id = 1`) dengan error **`SQLIntegrityConstraintViolationException: Cannot delete or update a parent row: a foreign key constraint fails`**. Hal ini terjadi karena `id` milik anggota tersebut sedang direferensikan sebagai *foreign key* (`anggota_id = 1`) pada tabel `peminjaman` melalui constraint **`fk_peminjaman_anggota`**, sehingga MySQL mencegah penghapusan data induk (*parent row*) demi menjaga integritas referensial data.

**📝 Eksperimen Praktikum 6**
1. Klik Stop di Laragon, lalu jalankan `UjiKoneksi`. Pesan apa yang muncul?
Jawaban: Muncul pesan **`Koneksi gagal: Communications link failure`** (disertai keterangan *Connection refused*), karena layanan server database MySQL di Laragon dalam keadaan mati (*stopped*) sehingga tidak ada proses yang mendengarkan permintaan koneksi pada port `3306`.

2. Ganti nama `config.properties` menjadi `config.txt`, lalu jalankan `UjiKoneksi`. Exception apa yang terjadi dan dari method mana?
Jawaban: Terjadi exception **`java.lang.IllegalStateException`** dengan pesan `"File config.properties tidak ditemukan. Salin config.example.properties menjadi config.properties."` yang dilempar (*thrown*) dari method **`bacaKonfigurasi()`** di dalam kelas **`KoneksiDatabase`**.

3. Di `CrudBukuKonsol`, ubah kode `PBO-101` menjadi `PBO-001`. Mengapa INSERT ditolak? Constraint apa yang bekerja?
Jawaban: Perintah `INSERT` ditolak oleh MySQL dengan error **`SQLIntegrityConstraintViolationException: Duplicate entry 'PBO-001' for key 'buku.kode'`** karena kode `'PBO-001'` sudah terdaftar di dalam tabel `buku`. Constraint yang bekerja adalah **`UNIQUE`** pada kolom `kode`.

4. Di method `cariJudul`, apa yang terjadi jika baris `ps.setString(1, "%" + kata + "%")` dihapus?
Jawaban: Program gagal menjalankan query dan melemparkan **`SQLException: No value specified for parameter 1`**, karena placeholder tanda tanya (`?`) pada query `WHERE judul LIKE ?` belum diisi nilainya sebelum `ps.executeQuery()` dijalankan.

**📝 Pertanyaan Refleksi**
1. Apa perbedaan `executeQuery` dan `executeUpdate`?
Jawaban: `executeQuery()` digunakan untuk menjalankan query pembacaan data (**`SELECT`**) dan mengembalikan objek **`ResultSet`** berisi baris hasil query, sedangkan `executeUpdate()` digunakan untuk perintah manipulasi data (**`INSERT`**, **`UPDATE`**, **`DELETE`**) atau DDL dan mengembalikan nilai **`int`** berupa jumlah baris yang terpengaruh.

2. Mengapa nomor parameter `PreparedStatement` dimulai dari 1 dan tidak mengikuti urutan kolom tabel?
Jawaban: Karena penomoran parameter pada `PreparedStatement` menghitung urutan kemunculan placeholder tanda tanya (**`?`**) di dalam teks query SQL dari kiri ke kanan (dimulai dari indeks `1`), bukan berdasarkan posisi kolom di dalam struktur tabel database.

3. Jelaskan dengan kata-kata sendiri mengapa input `admin' -- ` dapat membuat login tembus.
Jawaban: Pada query yang disusun dengan penggabungan string, tanda kutip tunggal (`'`) setelah `admin` menutup string username lebih awal, lalu tanda dua strip diikuti spasi (`-- `) dibaca oleh MySQL sebagai awal komentar SQL. Akibatnya, seluruh sisa query di belakangnya—termasuk pengecekan `AND password_hash = ...`—diabaikan oleh database, sehingga query cukup memeriksa apakah username `admin` ada di tabel dan login langsung berhasil tanpa memeriksa kata sandi.

4. Apa akibatnya jika `Connection` tidak pernah ditutup pada aplikasi yang berjalan lama?
Jawaban: Setiap koneksi yang dibuka memakai memori dan slot sesi aktif di server MySQL. Jika tidak pernah ditutup, jumlah koneksi aktif akan terus menumpuk hingga mencapai batas maksimal (`max_connections`), yang mengakibatkan kebocoran sumber daya (*resource leak*) dan membuat MySQL menolak permintaan koneksi baru dari pengguna maupun aplikasi lain.

5. Mengapa kredensial database tidak boleh ditulis di dalam kode?
Jawaban: Jika kredensial (URL, username, dan password) ditulis langsung (*hardcoded*) di dalam kode sumber, informasi sensitif tersebut akan ikut terunggah ke repositori publik seperti GitHub dan berisiko disalahgunakan; selain itu, konfigurasi menjadi sulit diubah saat aplikasi dipindahkan ke komputer atau server berbeda tanpa harus mengompilasi ulang kode.

**📝 Deklarasi Penggunaan AI:**
Dalam pengerjaan tugas Praktikum Pemrograman Berorientasi Objek 2 (Pertemuan 11: Akses Database dengan JDBC) ini, saya menggunakan bantuan kecerdasan buatan (**Google Gemini**) sebagai pendamping belajar (*coding assistant*).
Adapun cakupan bantuan AI yang digunakan meliputi:
1. Membantu memperbaiki kesalahan sintaks (*typo*) hasil penyalinan skrip SQL dan kode Java dari modul praktikum agar dapat dieksekusi di phpMyAdmin serta dikompilasi tanpa error di Apache NetBeans.
2. Membantu memecahkan kendala teknis (*troubleshooting*) selama proses konfigurasi proyek Maven, `config.properties`, serta sinkronisasi Git (`pull` dan `push`).
3. Memberikan panduan pemahaman konsep koneksi JDBC, `PreparedStatement`, pencegahan *SQL injection*, dan *constraint* database dalam menjawab pertanyaan analisis pada Eksperimen 6 serta Pertanyaan Refleksi.

Seluruh pembuatan database, perakitan proyek Maven, pengujian seluruh kelas konsol di NetBeans, serta pengunggahan ke repository GitHub dilakukan dan dipahami secara mandiri oleh saya.

---

## 📌 Pertemuan 12 (P12): Integrasi GUI dan Database dengan DAO (`p12-dao-jdbc-siperpus`)

**📝 Eksperimen Praktikum 6**
1. Tambahkan satu buku, tutup aplikasi, lalu jalankan lagi. Bandingkan dengan perilaku aplikasi Pertemuan 10.
Jawaban: Data buku baru tersebut **tetap tersimpan dan muncul kembali** di `JTable` saat aplikasi dijalankan ulang karena data ditulis secara permanen ke tabel `buku` di database MySQL melalui **`BukuDaoJdbc`**. Hal ini berbeda dengan Pertemuan 10 (**`BukuDaoMemori`**), di mana seluruh perubahan data hilang setiap kali aplikasi ditutup karena hanya disimpan sementara di memori (`ArrayList`).

2. Pilih buku `PBO-001` lalu klik Hapus. Mengapa penghapusan ditolak, dan dari mana pesan tersebut berasal?
Jawaban: Penghapusan ditolak dengan dialog kesalahan bertuliskan: **`"Buku tidak dapat dihapus karena sudah memiliki riwayat peminjaman."`** Hal ini terjadi karena baris data buku `PBO-001` masih direferensikan sebagai *foreign key* pada tabel `peminjaman`, sehingga MySQL melempar **`SQLIntegrityConstraintViolationException`**. Pesan ramah pengguna tersebut berasal dari blok `catch (SQLIntegrityConstraintViolationException e)` di dalam method **`hapus(int id)`** pada kelas **`BukuDaoJdbc`**, yang membungkus error database menjadi **`DataAksesException`** lalu ditampilkan oleh **`BukuController.jalankan()`**.

3. Klik Stop di Laragon, lalu klik tombol Cari. Pesan apa yang muncul? Jalankan kembali MySQL setelahnya.
Jawaban: Muncul dialog kesalahan bertuliskan **`"Data buku gagal dibaca. Detail: Communications link failure..."`** (disertai keterangan bahwa *driver* gagal terhubung ke server MySQL). Aplikasi tetap berjalan normal tanpa mengalami *crash* atau *force close* karena **`DataAksesException`** ditangkap secara terpusat oleh method **`jalankan()`** pada kelas **`BukuController`**.

4. Di HeidiSQL, jalankan `UPDATE buku SET judul = 'Pro Git Edisi 2' WHERE kode = 'GIT-001'`, lalu klik Cari di aplikasi. Mengapa tabel langsung berubah?
Jawaban: Judul buku `GIT-001` pada `JTable` langsung berubah menjadi `Pro Git Edisi 2` karena menekan tombol **Cari** memicu method **`muatData()`** pada **`BukuController`**. Method tersebut memanggil **`BukuDaoJdbc.cari()`** yang mengeksekusi query `SELECT` langsung ke server MySQL dan memperbarui isi **`BukuTableModel`** dengan data terbaru dari `ResultSet`.

5. Ganti kembali `new BukuDaoJdbc()` menjadi `BukuDaoMemori.denganContoh()`. Apakah aplikasi masih berjalan saat MySQL mati?
Jawaban: **Ya, aplikasi tetap berjalan lancar** tanpa pesan error meskipun layanan MySQL di Laragon dalam keadaan mati (*stopped*), karena **`BukuDaoMemori`** membaca dan menyimpan data langsung dari `ArrayList` di memori internal Java tanpa membuka koneksi JDBC ke server database.

**📝 Pertanyaan Refleksi**
1. Mengapa `AplikasiBuku` cukup mengubah satu baris untuk berpindah dari memori ke MySQL?
Jawaban: Karena penerapan **pola DAO dan pemrograman terhadap interface (`BukuDao`)**. Baik **`BukuDaoMemori`** maupun **`BukuDaoJdbc`** mengimplementasikan kontrak method yang sama dari interface **`BukuDao`**, sementara **`BukuController`** dan **`PanelBuku`** tidak bergantung pada kode SQL sama sekali sehingga cukup mengganti objek implementasi DAO saat inisialisasi di **`AplikasiBuku`**.

2. Apa keuntungan membungkus `SQLException` menjadi `DataAksesException`?
Jawaban: **`DataAksesException`** merupakan *unchecked exception* (turunan `RuntimeException`), sehingga kontrak method pada interface **`BukuDao`** tetap bersih tanpa harus mendeklarasikan `throws SQLException` yang terikat pada teknologi JDBC. Selain itu, pesan error teknis SQL dapat diterjemahkan menjadi pesan yang mudah dipahami pengguna dan ditangani terpusat di satu tempat pada **`BukuController`**.

3. Mengapa pemeriksaan kode ganda dilakukan di controller walaupun MySQL sudah memiliki constraint `UNIQUE`?
Jawaban: Agar aplikasi dapat memberikan umpan balik yang spesifik, cepat, dan ramah pengguna (seperti membuka kembali dialog input tanpa menghapus isian sebelumnya) sebelum perintah SQL dikirim ke database, sedangkan constraint **`UNIQUE`** di MySQL tetap berfungsi sebagai lapisan pengaman integritas data terakhir.

4. Kelas mana yang perlu diuji ulang jika struktur tabel `buku` berubah?
Jawaban: Kelas **`Buku`** (atribut dan constructor model), **`BukuDaoJdbc`** (query SQL `SELECT`/`INSERT`/`UPDATE`, pemetaan kolom pada method `keBuku()`, dan `isiParameter()`), serta **`PanelBuku` / `DialogBuku` / `BukuTableModel`** apabila perubahan kolom tersebut juga perlu ditampilkan atau diinputkan pada antarmuka pengguna.

5. Bagaimana kelompok Anda membagi pekerjaan DAO, view, dan controller untuk dua tabel master?
Jawaban: Pekerjaan dibagi secara paralel berdasarkan lapisan arsitektur MVC-DAO pada dua tabel master proyek kelompok (**GoRent**): satu anggota menyiapkan skrip SQL (`database/db_gorent.sql`) beserta konfigurasi koneksi (`Database.java` dan `DataAksesException.java`); satu anggota mengimplementasikan kelas JDBC DAO untuk kedua tabel master menggunakan `PreparedStatement`; serta dua anggota lainnya menyusun antarmuka Swing (`Panel` & `Dialog`) dan kelas `Controller` yang membungkus setiap aksi CRUD dengan penanganan `DataAksesException`.

**📝 Deklarasi Penggunaan AI:**
Dalam pengerjaan tugas Praktikum Pemrograman Berorientasi Objek 2 (Pertemuan 12: Integrasi GUI dan Database dengan DAO) ini, saya menggunakan bantuan kecerdasan buatan (**Google Gemini**) sebagai pendamping belajar (*coding assistant*).
Adapun cakupan bantuan AI yang digunakan meliputi:
1. Membantu penyusunan dan pengecekan kode implementasi koneksi serta akses data JDBC (`Database.java`, `DataAksesException.java`, `BukuDaoJdbc.java`, dan penyesuaian `BukuController.java`) agar sesuai dengan arsitektur MVC-DAO.
2. Membantu memecahkan kendala teknis (*troubleshooting*) saat penyalinan proyek Maven `p12-dao-jdbc-siperpus`, konfigurasi `pom.xml`, serta penempatan file `config.properties` dan `.gitignore` di Apache NetBeans.
3. Memberikan panduan pemahaman konsep pola DAO, pemetaan `ResultSet`, penanganan *exception* database, dan validasi integritas data dalam menjawab pertanyaan analisis pada Eksperimen 6 serta Pertanyaan Refleksi.

Seluruh pembuatan paket dan kelas di Apache NetBeans, pengujian seluruh operasi CRUD serta 5 skenario eksperimen dengan MySQL di Laragon, hingga pengunggahan ke repository GitHub dilakukan dan dipahami secara mandiri oleh saya.

---

## 📌 Pertemuan 13 (P13): Exception Handling dan Unit Test (`p13-exception-junit`)

**📸 Bukti Hasil Eksekusi Unit Test JUnit 5 (Screenshot):**
<img width="428" height="134" alt="image" src="https://github.com/user-attachments/assets/a8b67137-7812-4c87-b1f4-7227a3e83774" />

**📝 Catatan Hasil Eksperimen Praktikum 6**
1. Ubah `DENDA_PER_HARI` menjadi `2000`.
   Jawaban: Saat test dijalankan ulang, terdapat **3 test gagal** pada `PeminjamanServiceTest`, yaitu:
   - `kembaliTerlambatDikenaiDenda`: `expected: <3000> but was: <6000>`
   - `hitungDendaSesuaiHariTerlambat(1, 1000)`: `expected: <1000> but was: <2000>`
   - `hitungDendaSesuaiHariTerlambat(5, 5000)`: `expected: <5000> but was: <10000>`
   Hal ini terjadi karena seluruh perhitungan denda berlipat ganda menjadi Rp2.000/hari, sehingga tidak lagi sesuai dengan ekspektasi aturan bisnis Rp1.000/hari pada unit test.

2. Pada `hitungDenda`, ganti `Math.max(0, hariTerlambat) * DENDA_PER_HARI` menjadi `hariTerlambat * DENDA_PER_HARI`.
   Jawaban: Test berparameter **`hitungDendaSesuaiHariTerlambat(-2, 0)`** gagal dengan pesan **`expected: <0> but was: <-2000>`**. Tanpa fungsi `Math.max(0, ...)`, pengembalian buku 2 hari lebih awal dari jatuh tempo justru menghasilkan denda bernilai negatif.

3. Pada `kembalikan`, jadikan pemeriksaan `sudahKembali()` sebagai komentar.
   Jawaban: Test **`kembalikanDuaKaliDitolak`** gagal dengan pesan **`Expected AturanPeminjamanException to be thrown, but nothing was thrown.`**. Karena validasi pengembalian ganda dimatikan, buku dapat dikembalikan dua kali berturut-turut dan stok buku berisiko bertambah dua kali lipat dari jumlah seharusnya.

4. Hapus anotasi `@BeforeEach` pada `PeminjamanServiceTest`.
   Jawaban: Seluruh test mengalami error **`NullPointerException`** (karena method `siapkanData()` tidak pernah dieksekusi sebelum setiap test), sehingga objek `service`, `bukuDao`, `buku`, dan `anggota` masih bernilai `null` saat test berjalan.

**📝 Pertanyaan Refleksi**
1. Mengapa `AturanPeminjamanException` *checked*, sedangkan `DataAksesException` *unchecked*?
   Jawaban: `AturanPeminjamanException` dibuat *checked* (turunan `Exception`) karena kondisi seperti stok habis, batas pinjam tercapai, atau pengembalian ganda adalah kondisi bisnis wajar yang memang harus diantisipasi dan ditangani oleh pemanggil (misalnya menampilkan pesan ke pengguna). Sebaliknya, `DataAksesException` dibuat *unchecked* (turunan `RuntimeException`) karena kegagalan teknis database jarang bisa diperbaiki langsung di setiap tempat pemanggilan sehingga cukup ditangani secara terpusat di lapisan atas.

2. Apa perbedaan pesan untuk pengguna dan catatan log untuk programmer?
   Jawaban: Pesan untuk pengguna ditulis singkat, jelas, dan dalam bahasa sehari-hari yang ramah agar pengguna tahu apa yang harus dilakukan (contoh: `"Stok buku sedang habis."`). Sementara itu, catatan log (`java.util.logging`) berisi informasi teknis seperti waktu kejadian, nama kelas, ID transaksi, atau detail error yang dibutuhkan programmer untuk melacak aktivitas sistem dan *debugging*.

3. Mengapa unit test service tidak memakai MySQL?
   Jawaban: Karena unit test `PeminjamanService` menggunakan implementasi DAO di memori (`BukuDaoMemori`, `AnggotaDaoMemori`, `PeminjamanDaoMemori`). Pendekatan ini membuat pengujian berjalan jauh lebih cepat (hanya dalam hitungan milidetik), terisolasi, tidak bergantung pada layanan MySQL yang sedang menyala, dan tidak mengotori data asli di database.

4. Test mana yang gagal pada eksperimen nomor 2, dan apa arti kegagalan tersebut?
   Jawaban: Test yang gagal adalah `hitungDendaSesuaiHariTerlambat` pada kasus input **`selisihHari = -2`** (`expected: <0> but was: <-2000>`). Kegagalan tersebut menunjukkan bahwa tanpa pembatasan nilai minimum `0` (`Math.max`), logika perhitungan denda memiliki bug karena menghasilkan nilai denda negatif saat buku dikembalikan lebih cepat dari tanggal jatuh tempo.

5. Apa manfaat menulis test lebih dahulu seperti pada latihan perpanjangan?
   Jawaban: Dengan adanya test terlebih dahulu, spesifikasi dan batasan aturan bisnis (tambah 7 hari, maksimal 1 kali perpanjangan, tidak boleh terlambat, dan tidak boleh sudah dikembalikan) menjadi sangat jelas sejak awal. Selain itu, kita bisa langsung memastikan apakah kode method `perpanjang()` yang ditulis sudah benar dan bebas regresi cukup dengan menjalankan ulang seluruh test hingga hijau semua.

**📝 Deklarasi Penggunaan AI:**
Dalam pengerjaan tugas Praktikum Pemrograman Berorientasi Objek 2 (Pertemuan 13: Exception Handling dan Unit Test) ini, saya menggunakan bantuan kecerdasan buatan (**Google Gemini**) sebagai pendamping belajar (*coding assistant*).
Adapun cakupan bantuan AI yang digunakan meliputi:
1. Membantu menyusun struktur proyek Maven `p13-exception-junit`, konfigurasi dependensi JUnit 5 di `pom.xml`, serta merapikan sintaks kode Java dari modul praktikum.
2. Membantu memverifikasi implementasi method `perpanjang()` pada `PeminjamanService` agar seluruh 33 skenario pengujian (`ValidatorTest`, `PeminjamanServiceTest`, dan `PerpanjanganTest`) lulus.
3. Memberikan panduan pemahaman konsep *checked/unchecked exception*, `java.util.logging`, dan *unit testing* JUnit 5 dalam menyusun catatan eksperimen serta menjawab pertanyaan refleksi.
Seluruh pembuatan proyek di Apache NetBeans, pelaksanaan *unit test*, pengambilan bukti *screenshot*, hingga pengunggahan ke repository GitHub dilakukan dan dipahami secara mandiri oleh saya.
