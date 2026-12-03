# Project-UTS

# Sistem Penjualan Pulsa

# Latar Belakang
Pulsa telepon seluler masih menjadi kebutuhan sehari-hari masyarakat, terutama bagi pengguna yang belum memakai paket data berlangganan atau yang membutuhkan isi ulang secara mendadak. Kebutuhan ini membuat konter pulsa kecil tetap ramai, dengan transaksi yang berulang sepanjang hari dalam nominal yang relatif kecil.

Pada usaha sekecil itu, pencatatan sering masih dilakukan secara manual di buku atau hanya mengandalkan ingatan. Cara ini mudah menimbulkan kesalahan, mulai dari salah menghitung harga dan kembalian, salah mengetik nomor tujuan, sampai kesulitan merekap pendapatan. Pemilik juga sering tidak mengetahui sisa saldo modalnya dengan tepat, sehingga saldo bisa habis ketika pelanggan sedang menunggu.

Kesalahan-kesalahan tersebut dapat dikurangi dengan program komputer yang mengerjakan perhitungan dan pemeriksaan data secara otomatis. Karena itu, pada proyek UTS Algoritma Pemrograman ini dibuat sistem penjualan pulsa sederhana berbasis Java yang berjalan di console, sekaligus sebagai sarana menerapkan konsep dasar algoritma seperti percabangan, perulangan, array, dan fungsi.

# Studi Kasus
Studi kasus yang digunakan adalah Konter Berkah Pulsa, sebuah konter pulsa kecil yang dijaga satu orang. Konter ini menjual pulsa dari lima operator, yaitu Telkomsel, Indosat, XL, Tri, dan Smartfren, dengan lima pilihan nominal: Rp 5.000, Rp 10.000, Rp 20.000, Rp 50.000, dan Rp 100.000. Pelanggan datang menyebutkan operator, nominal, dan nomor HP tujuan, lalu membayar tunai.

Saat ini penjaga mencatat setiap penjualan di buku, sedangkan harga dan kembalian dihitung secara manual. Pemilik baru mengetahui omzet setelah menjumlahkan catatan satu per satu, dan saldo modal pulsa baru dicek setelah ada pelanggan yang gagal dilayani.

Aturan penjualan di konter ini adalah sebagai berikut:
Pulsa Rp 5.000: biaya admin Rp 1.000, tanpa diskon.
Pulsa Rp 10.000: biaya admin Rp 1.500, tanpa diskon.
Pulsa Rp 20.000: biaya admin Rp 2.000, tanpa diskon.
Pulsa Rp 50.000: biaya admin Rp 2.500, diskon 50% dari biaya admin (Rp 1.250).
Pulsa Rp 100.000: biaya admin Rp 3.000, gratis biaya admin.
Harga yang dibayar pelanggan adalah nominal pulsa ditambah biaya admin dikurangi diskon. Saldo awal konter adalah Rp 500.000 dan berkurang sebesar nominal setiap pulsa terjual. Pemilik dapat menambah saldo (kulakan) sebesar Rp 10.000 sampai Rp 10.000.000 dengan batas saldo maksimum Rp 20.000.000.

Dari kondisi tersebut, sistem yang dibuat harus mampu menghitung harga dan kembalian otomatis, memeriksa nomor HP (diawali 08, 10 sampai 13 digit) dan uang pembayaran, memantau saldo konter, serta menampilkan laporan penjualan. Sebagai batasan, riwayat transaksi disimpan di memori untuk maksimal 100 transaksi dan tidak disimpan ke file.

# ALGORITMA SISTEM PENJUALAN PULSA KONTER BERKAH PULSA
```
1. Mulai.
2. Inisialisasi data: saldoKonter = 500.000, jumlahTransaksi = 0, siapkan array riwayat (nomor HP, operator, nominal, total) berkapasitas 100, daftar operator (Telkomsel, Indosat, XL, Tri, Smartfren), dan daftar nominal (5.000, 10.000, 20.000, 50.000, 100.000).
3. Tampilkan menu utama beserta saldo konter: 1. Jual pulsa, 2. Laporan penjualan, 3. Tambah saldo konter, 4. Informasi program, 5. Keluar.
4. Baca pilihan menu. Jika input bukan angka, tampilkan pesan error dan ulangi pembacaan.
5. Jika pilihan = 1 (Jual pulsa):
   5.1 Jika jumlahTransaksi >= 100, tampilkan "riwayat penuh", lalu kembali ke langkah 3.
   5.2 Tampilkan daftar operator, baca pilihan (1-5). Ulangi jika di luar rentang.
   5.3 Tampilkan daftar nominal, baca pilihan (1-5). Ulangi jika di luar rentang.
   5.4 Jika nominal > saldoKonter, tampilkan "saldo tidak cukup", lalu kembali ke langkah 3.
   5.5 Baca nomor HP. Ulangi sampai nomor hanya berisi angka, diawali 08, dan panjangnya 10-13 digit.
   5.6 Tentukan biaya admin: 5.000 = 1.000; 10.000 = 1.500; 20.000 = 2.000; 50.000 = 2.500; 100.000 = 3.000.
   5.7 Tentukan diskon admin: jika nominal >= 100.000, diskon = admin; jika nominal >= 50.000, diskon = admin / 2; selain itu diskon = 0.
   5.8 Hitung total = nominal + admin - diskon, lalu tampilkan rincian harga.
   5.9 Baca uang diterima. Jika negatif, tampilkan error dan ulangi. Jika 0, batalkan transaksi dan kembali ke langkah 3. Jika kurang dari total, tampilkan kekurangan dan ulangi. Jika cukup, lanjut.
   5.10 Hitung kembalian = uang - total.
   5.11 Simpan transaksi ke array riwayat, tambah jumlahTransaksi dengan 1, kurangi saldoKonter dengan nominal.
   5.12 Cetak struk, tunggu Enter, lalu kembali ke langkah 3.
6. Jika pilihan = 2 (Laporan penjualan):
   6.1 Jika jumlahTransaksi = 0, tampilkan "belum ada transaksi", lalu kembali ke langkah 3.
   6.2 Set totalOmzet = 0 dan indexTerbesar = 0.
   6.3 Untuk setiap transaksi dari pertama sampai terakhir: tampilkan datanya, tambahkan total bayar ke totalOmzet, dan jika total bayarnya lebih besar dari transaksi terbesar sementara, perbarui indexTerbesar.
   6.4 Hitung rata-rata = totalOmzet / jumlahTransaksi.
   6.5 Tentukan kategori omzet: totalOmzet < 100.000 = Rendah; totalOmzet < 500.000 = Sedang; selain itu Tinggi.
   6.6 Tampilkan jumlah transaksi, total omzet, rata-rata, transaksi terbesar, kategori, dan sisa saldo. Tunggu Enter, lalu kembali ke langkah 3.
7. Jika pilihan = 3 (Tambah saldo konter):
   7.1 Tampilkan saldo saat ini dan batas top-up (Rp 10.000 - Rp 10.000.000).
   7.2 Baca nominal tambah saldo.
   7.3 Jika nominal <= 0, tampilkan error. Jika di luar batas top-up, tampilkan error. Jika saldoKonter + nominal > 20.000.000, tampilkan error. Selain itu, tambahkan nominal ke saldoKonter dan tampilkan saldo baru.
   7.4 Tunggu Enter, lalu kembali ke langkah 3.
8. Jika pilihan = 4 (Informasi program): tampilkan informasi program, tunggu Enter, lalu kembali ke langkah 3.
9. Jika pilihan = 5 (Keluar): tampilkan ucapan terima kasih, lalu lanjut ke langkah 11.
10. Jika pilihan selain 1-5: tampilkan "pilihan menu tidak valid", lalu kembali ke langkah 3.
11. Selesai.
```


<img width="808" height="881" alt="image" src="https://github.com/user-attachments/assets/707c38c0-2feb-4540-bb25-c348c8f15bd6" />
<img width="808" height="1488" alt="image" src="https://github.com/user-attachments/assets/049160ef-0bf5-4720-ba76-ab5c9377aab3" />

