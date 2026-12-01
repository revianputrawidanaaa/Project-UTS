# Project-UTS

# Sistem Penjualan Pulsa

# Latar Belakang
Konter Berkah Pulsa adalah usaha kecil yang menjual pulsa dari berbagai operator seperti Telkomsel, Indosat, XL, Tri, dan Smartfren. Selama ini pencatatan penjualan dilakukan secara manual di buku. Cara tersebut rawan salah hitung harga dan kembalian, salah ketik nomor HP pelanggan, serta menyulitkan pemilik ketika ingin mengetahui omzet. Saldo modal pulsa juga sering tidak terpantau, sehingga penjual baru sadar saldonya habis saat pelanggan sudah menunggu.
Untuk mengatasi masalah tersebut, dibuat program kasir sederhana berbasis Java yang berjalan di console. Program ini:
•	menghitung harga jual secara otomatis (nominal pulsa + biaya admin - diskon),
•	memvalidasi nomor HP dan uang pembayaran,
•	memantau saldo modal konter setiap kali ada penjualan,
•	merekap seluruh transaksi menjadi laporan omzet.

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

