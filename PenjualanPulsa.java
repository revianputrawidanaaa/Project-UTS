import java.util.Scanner;

/**
 * PROJECT UTS ALGORITMA PEMROGRAMAN
 * Tema      : Sistem Penjualan Pulsa
 * Studi kasus: Konter "Berkah Pulsa"
 *
 * Fitur utama:
 *   1. Jual pulsa (pilih operator, nominal, nomor HP, pembayaran)
 *   2. Laporan penjualan (riwayat, total omzet, transaksi terbesar)
 *   3. Tambah saldo konter (kulakan / top-up modal pulsa)
 *   4. Informasi program
 *   5. Keluar
 */
public class PenjualanPulsa {

    // ===================== KONSTANTA =====================
    static final int MAKS_TRANSAKSI = 100;          // kapasitas riwayat
    static final int TOPUP_MIN = 10000;             // minimal tambah saldo
    static final int TOPUP_MAKS = 10000000;         // maksimal tambah saldo
    static final int SALDO_MAKS = 20000000;         // batas saldo konter
    static final int SALDO_AWAL = 500000;           // saldo awal konter

    static final String[] OPERATOR = {"Telkomsel", "Indosat", "XL", "Tri", "Smartfren"};
    static final int[] NOMINAL = {5000, 10000, 20000, 50000, 100000};

    // ===================== DATA GLOBAL =====================
    static Scanner sc = new Scanner(System.in);
    static int saldoKonter = SALDO_AWAL;
    static int jumlahTransaksi = 0;

    // Riwayat transaksi disimpan dalam array
    static String[] riwayatNomor = new String[MAKS_TRANSAKSI];
    static String[] riwayatOperator = new String[MAKS_TRANSAKSI];
    static int[] riwayatNominal = new int[MAKS_TRANSAKSI];
    static int[] riwayatTotal = new int[MAKS_TRANSAKSI];

    // ===================== MAIN =====================
    public static void main(String[] args) {
        int pilihan;

        // Perulangan menu: berhenti saat pengguna memilih 5 (keluar)
        do {
            tampilMenu();
            pilihan = bacaAngka("Pilih menu: ");

            switch (pilihan) {
                case 1:
                    menuJualPulsa();
                    tungguEnter();
                    break;
                case 2:
                    menuLaporan();
                    tungguEnter();
                    break;
                case 3:
                    menuTambahSaldo();
                    tungguEnter();
                    break;
                case 4:
                    menuInformasi();
                    tungguEnter();
                    break;
                case 5:
                    System.out.println("\nTerima kasih, program selesai. Sampai jumpa!");
                    break;
                default:
                    System.out.println("[ERROR] Pilihan menu tidak valid. Masukkan angka 1-5.");
            }
        } while (pilihan != 5);
    }

    // ===================== TAMPILAN MENU =====================
    static void tampilMenu() {
        System.out.println();
        System.out.println("====================================");
        System.out.println("   SISTEM PENJUALAN PULSA");
        System.out.println("   Konter Berkah Pulsa");
        System.out.println("====================================");
        System.out.println("Saldo konter : " + rupiah(saldoKonter));
        System.out.println("------------------------------------");
        System.out.println("1. Jual pulsa");
        System.out.println("2. Laporan penjualan");
        System.out.println("3. Tambah saldo konter");
        System.out.println("4. Informasi program");
        System.out.println("5. Keluar");
    }

    // ===================== MENU 1: JUAL PULSA =====================
    static void menuJualPulsa() {
        System.out.println("\n--- JUAL PULSA ---");

        // Validasi kapasitas riwayat
        if (jumlahTransaksi >= MAKS_TRANSAKSI) {
            System.out.println("[ERROR] Riwayat transaksi penuh (maks " + MAKS_TRANSAKSI + ").");
            return;
        }

        // 1) Pilih operator
        System.out.println("Pilih operator:");
        for (int i = 0; i < OPERATOR.length; i++) {
            System.out.println((i + 1) + ". " + OPERATOR[i]);
        }
        int op = bacaPilihan("Operator (1-" + OPERATOR.length + "): ", 1, OPERATOR.length);

        // 2) Pilih nominal
        System.out.println("\nPilih nominal pulsa:");
        for (int i = 0; i < NOMINAL.length; i++) {
            System.out.println((i + 1) + ". " + rupiah(NOMINAL[i]));
        }
        int pn = bacaPilihan("Nominal (1-" + NOMINAL.length + "): ", 1, NOMINAL.length);
        int nominal = NOMINAL[pn - 1];

        // Cek ketersediaan saldo konter
        if (nominal > saldoKonter) {
            System.out.println("[ERROR] Saldo konter tidak cukup untuk nominal ini.");
            System.out.println("        Silakan tambah saldo lewat menu 3.");
            return;
        }

        // 3) Input nomor HP (divalidasi)
        String nomorHp = bacaNomorHp();

        // 4) Hitung harga
        int margin = hitungMargin(nominal);
        int harga = nominal + margin;
        int diskon = hitungDiskon(nominal, margin);
        int total = harga - diskon;

        System.out.println("\n--- RINCIAN HARGA ---");
        System.out.println("Operator      : " + OPERATOR[op - 1]);
        System.out.println("Nomor HP      : " + nomorHp);
        System.out.println("Nominal pulsa : " + rupiah(nominal));
        System.out.println("Biaya admin   : " + rupiah(margin));
        System.out.println("Diskon admin  : " + rupiah(diskon));
        System.out.println("TOTAL BAYAR   : " + rupiah(total));

        // 5) Pembayaran (perulangan sampai uang cukup atau dibatalkan)
        int uang;
        while (true) {
            uang = bacaAngka("Uang diterima (0 = batal): ");
            if (uang < 0) {
                System.out.println("[ERROR] Uang tidak boleh negatif.");
            } else if (uang == 0) {
                System.out.println("Transaksi dibatalkan.");
                return;
            } else if (uang < total) {
                System.out.println("[ERROR] Uang kurang " + rupiah(total - uang) + ".");
            } else {
                break;
            }
        }
        int kembalian = uang - total;

        // 6) Simpan transaksi & kurangi saldo konter
        riwayatNomor[jumlahTransaksi] = nomorHp;
        riwayatOperator[jumlahTransaksi] = OPERATOR[op - 1];
        riwayatNominal[jumlahTransaksi] = nominal;
        riwayatTotal[jumlahTransaksi] = total;
        jumlahTransaksi++;
        saldoKonter -= nominal;

        // 7) Cetak struk
        System.out.println("\n========== STRUK PEMBELIAN ==========");
        System.out.println("Transaksi ke- : " + jumlahTransaksi);
        System.out.println("Operator      : " + OPERATOR[op - 1]);
        System.out.println("Nomor HP      : " + nomorHp);
        System.out.println("Pulsa         : " + rupiah(nominal));
        System.out.println("Total bayar   : " + rupiah(total));
        System.out.println("Uang diterima : " + rupiah(uang));
        System.out.println("Kembalian     : " + rupiah(kembalian));
        System.out.println("Status        : PULSA BERHASIL DIKIRIM");
        System.out.println("=====================================");
    }

    // Biaya admin berdasarkan nominal (switch-case)
    static int hitungMargin(int nominal) {
        int margin;
        switch (nominal) {
            case 5000:
                margin = 1000;
                break;
            case 10000:
                margin = 1500;
                break;
            case 20000:
                margin = 2000;
                break;
            case 50000:
                margin = 2500;
                break;
            default:
                margin = 3000;
        }
        return margin;
    }

    // Diskon biaya admin: gratis admin untuk pulsa >= 100.000,
    // potongan 50% admin untuk pulsa >= 50.000, selain itu tidak ada diskon
    static int hitungDiskon(int nominal, int margin) {
        if (nominal >= 100000) {
            return margin;
        } else if (nominal >= 50000) {
            return margin / 2;
        } else {
            return 0;
        }
    }

    // ===================== MENU 2: LAPORAN =====================
    static void menuLaporan() {
        System.out.println("\n--- LAPORAN PENJUALAN ---");

        if (jumlahTransaksi == 0) {
            System.out.println("Belum ada transaksi.");
            return;
        }

        System.out.println("No | Operator   | Nomor HP       | Nominal    | Total Bayar");
        System.out.println("---+------------+----------------+------------+------------");

        int totalOmzet = 0;
        int indexTerbesar = 0;

        // Perulangan: tampilkan semua transaksi & hitung agregat
        for (int i = 0; i < jumlahTransaksi; i++) {
            System.out.printf("%-2d | %-10s | %-14s | %-10s | %s%n",
                    i + 1, riwayatOperator[i], riwayatNomor[i],
                    rupiah(riwayatNominal[i]), rupiah(riwayatTotal[i]));

            totalOmzet += riwayatTotal[i];
            if (riwayatTotal[i] > riwayatTotal[indexTerbesar]) {
                indexTerbesar = i;
            }
        }

        // Pembagi = jumlahTransaksi (sudah dipastikan > 0 di atas)
        double rataRata = (double) totalOmzet / jumlahTransaksi;

        String kategori;
        if (totalOmzet < 100000) {
            kategori = "Rendah";
        } else if (totalOmzet < 500000) {
            kategori = "Sedang";
        } else {
            kategori = "Tinggi";
        }

        System.out.println("\nJumlah transaksi   : " + jumlahTransaksi);
        System.out.println("Total omzet        : " + rupiah(totalOmzet));
        System.out.println("Rata-rata/transaksi: " + rupiah((int) Math.round(rataRata)));
        System.out.println("Transaksi terbesar : No. " + (indexTerbesar + 1)
                + " (" + rupiah(riwayatTotal[indexTerbesar]) + ")");
        System.out.println("Kategori omzet     : " + kategori);
        System.out.println("Sisa saldo konter  : " + rupiah(saldoKonter));
    }

    // ===================== MENU 3: TAMBAH SALDO =====================
    static void menuTambahSaldo() {
        System.out.println("\n--- TAMBAH SALDO KONTER ---");
        System.out.println("Saldo saat ini : " + rupiah(saldoKonter));
        System.out.println("Batas top-up   : " + rupiah(TOPUP_MIN) + " - " + rupiah(TOPUP_MAKS));

        int tambah = bacaAngka("Nominal tambah saldo: ");

        if (tambah <= 0) {
            System.out.println("[ERROR] Nominal harus lebih dari 0 (tidak boleh negatif).");
        } else if (tambah < TOPUP_MIN || tambah > TOPUP_MAKS) {
            System.out.println("[ERROR] Nominal di luar batas "
                    + rupiah(TOPUP_MIN) + " - " + rupiah(TOPUP_MAKS) + ".");
        } else if (saldoKonter + tambah > SALDO_MAKS) {
            System.out.println("[ERROR] Saldo melebihi batas maksimum " + rupiah(SALDO_MAKS) + ".");
        } else {
            saldoKonter += tambah;
            System.out.println("Saldo berhasil ditambah. Saldo baru: " + rupiah(saldoKonter));
        }
    }

    // ===================== MENU 4: INFORMASI =====================
    static void menuInformasi() {
        System.out.println("\n--- INFORMASI PROGRAM ---");
        System.out.println("Nama program : Sistem Penjualan Pulsa");
        System.out.println("Studi kasus  : Konter Berkah Pulsa");
        System.out.println("Bahasa       : Java");
        System.out.println("Operator     : Telkomsel, Indosat, XL, Tri, Smartfren");
        System.out.println("Nominal      : 5rb, 10rb, 20rb, 50rb, 100rb");
        System.out.println("Diskon       : admin 50% (pulsa >= 50rb), gratis admin (pulsa >= 100rb)");
        System.out.println("Kapasitas    : " + MAKS_TRANSAKSI + " transaksi");
    }

    // ===================== FUNGSI BANTU =====================

    // Membaca bilangan bulat; mengulang sampai input berupa angka
    static int bacaAngka(String pesan) {
        while (true) {
            System.out.print(pesan);
            String teks = sc.nextLine().trim();
            try {
                return Integer.parseInt(teks);
            } catch (NumberFormatException e) {
                System.out.println("[ERROR] Input harus berupa angka bulat yang valid.");
            }
        }
    }

    // Membaca pilihan dalam rentang [min, maks]; mengulang jika di luar rentang
    static int bacaPilihan(String pesan, int min, int maks) {
        int nilai;
        do {
            nilai = bacaAngka(pesan);
            if (nilai < min || nilai > maks) {
                System.out.println("[ERROR] Pilihan harus antara " + min + " dan " + maks + ".");
            }
        } while (nilai < min || nilai > maks);
        return nilai;
    }

    // Membaca nomor HP: harus angka semua, diawali 08, panjang 10-13 digit
    static String bacaNomorHp() {
        while (true) {
            System.out.print("\nNomor HP tujuan (contoh 081234567890): ");
            String nomor = sc.nextLine().trim();

            boolean semuaAngka = nomor.length() > 0;
            for (int i = 0; i < nomor.length(); i++) {
                char c = nomor.charAt(i);
                if (c < '0' || c > '9') {
                    semuaAngka = false;
                }
            }

            if (!semuaAngka) {
                System.out.println("[ERROR] Nomor HP hanya boleh berisi angka.");
            } else if (!nomor.startsWith("08")) {
                System.out.println("[ERROR] Nomor HP harus diawali 08.");
            } else if (nomor.length() < 10 || nomor.length() > 13) {
                System.out.println("[ERROR] Panjang nomor HP harus 10-13 digit.");
            } else {
                return nomor;
            }
        }
    }

    // Format angka menjadi "Rp 1.234.567"
    static String rupiah(int nilai) {
        return String.format("Rp %,d", nilai).replace(',', '.');
    }

    static void tungguEnter() {
        System.out.print("\nTekan Enter untuk kembali ke menu utama...");
        sc.nextLine();
    }
}
