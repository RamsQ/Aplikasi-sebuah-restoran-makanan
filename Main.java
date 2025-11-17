import java.util.Scanner;

public class Main {
    static Scanner input = new Scanner(System.in);

    // Array menu
    static Menu[] daftarMenu = new Menu[20];
    static int jumlahMenu = 0;

    // Array pesanan
    static String[] pesananNama = new String[50];
    static int[] pesananJumlah = new int[50];
    static int jumlahPesanan = 0;

    public static void main(String[] args) {
        // Tambahkan menu default
        tambahMenuAwal();

        int pilihan;

        do {
            System.out.println("\n=== Aplikasi Restoran ===");
            System.out.println("1. Menu Pelanggan");
            System.out.println("2. Manajemen Menu (Pemilik)");
            System.out.println("3. Keluar");
            System.out.print("Pilih menu: ");
            pilihan = input.nextInt();
            input.nextLine();

            switch (pilihan) {
                case 1:
                    menuPelanggan();
                    break;
                case 2:
                    menuPemilik();
                    break;
                case 3:
                    System.out.println("Terima kasih!");
                    break;
                default:
                    System.out.println("Pilihan tidak tersedia.");
            }

        } while (pilihan != 3);
    }

    // =============================
    //   MENU DEFAULT
    // =============================
    static void tambahMenuAwal() {
        daftarMenu[jumlahMenu++] = new Menu("Nasi Goreng", 20000, "makanan");
        daftarMenu[jumlahMenu++] = new Menu("Ayam Geprek", 25000, "makanan");
        daftarMenu[jumlahMenu++] = new Menu("Mie Ayam", 18000, "makanan");
        daftarMenu[jumlahMenu++] = new Menu("Sate Ayam", 22000, "makanan");

        daftarMenu[jumlahMenu++] = new Menu("Es Teh", 5000, "minuman");
        daftarMenu[jumlahMenu++] = new Menu("Jus Jeruk", 12000, "minuman");
        daftarMenu[jumlahMenu++] = new Menu("Air Mineral", 4000, "minuman");
        daftarMenu[jumlahMenu++] = new Menu("Kopi Susu", 15000, "minuman");
    }

    // =============================
    //   MENU PELANGGAN
    // =============================
    static void menuPelanggan() {
        jumlahPesanan = 0;

        System.out.println("\n=== MENU PELANGGAN ===");
        tampilkanMenu();

        while (true) {
            System.out.print("Masukkan nama menu (atau 'selesai'): ");
            String nama = input.nextLine();

            if (nama.equalsIgnoreCase("selesai")) break;

            if (!menuAda(nama)) {
                System.out.println("Menu tidak ditemukan. Ulangi!");
                continue;
            }

            System.out.print("Jumlah: ");
            int jml = input.nextInt();
            input.nextLine();

            pesananNama[jumlahPesanan] = nama;
            pesananJumlah[jumlahPesanan] = jml;
            jumlahPesanan++;

            System.out.println("Pesanan ditambahkan!\n");
        }

        cetakStruk();
    }

    static boolean menuAda(String nama) {
        for (int i = 0; i < jumlahMenu; i++) {
            if (daftarMenu[i].nama.equalsIgnoreCase(nama)) {
                return true;
            }
        }
        return false;
    }

    // =============================
    //   CETAK STRUK
    // =============================
    static void cetakStruk() {
        System.out.println("\n=========== STRUK PEMBAYARAN ===========");

        double total = 0;
        boolean dapatPromoMinuman = false;

        // Hitung total
        for (int i = 0; i < jumlahPesanan; i++) {
            Menu m = cariMenu(pesananNama[i]);
            double subTotal = m.harga * pesananJumlah[i];
            total += subTotal;

            if (m.kategori.equals("minuman") && total > 50000) {
                dapatPromoMinuman = true;
            }

            System.out.println(pesananNama[i] + " x " + pesananJumlah[i] +
                    " = Rp " + subTotal);
        }

        System.out.println("----------------------------------------");
        System.out.println("Total Pesanan: Rp " + total);

        // Promo beli 1 gratis 1
        if (dapatPromoMinuman) {
            System.out.println("Promo Minuman: BELI 1 GRATIS 1 (minuman termurah)");
        }

        // Diskon 10%
        double diskon = 0;
        if (total > 100000) {
            diskon = total * 0.10;
            System.out.println("Diskon 10%: -Rp " + diskon);
        }

        total -= diskon;

        // Pajak 10%
        double pajak = total * 0.10;
        System.out.println("Pajak 10%: Rp " + pajak);

        // Service charge
        double service = 2000;
        System.out.println("Biaya Pelayanan: Rp " + service);

        double grandTotal = total + pajak + service;

        System.out.println("----------------------------------------");
        System.out.println("Total Akhir: Rp " + grandTotal);
        System.out.println("========================================\n");
    }

    static Menu cariMenu(String nama) {
        for (int i = 0; i < jumlahMenu; i++) {
            if (daftarMenu[i].nama.equalsIgnoreCase(nama))
                return daftarMenu[i];
        }
        return null;
    }

    // =============================
    //   MENU PEMILIK
    // =============================
    static void menuPemilik() {
        int pilih;

        do {
            System.out.println("\n=== MANAJEMEN MENU ===");
            System.out.println("1. Tambah Menu");
            System.out.println("2. Ubah Harga Menu");
            System.out.println("3. Hapus Menu");
            System.out.println("4. Lihat Semua Menu");
            System.out.println("5. Kembali");
            System.out.print("Pilih: ");
            pilih = input.nextInt();
            input.nextLine();

            switch (pilih) {
                case 1:
                    tambahMenuBaru();
                    break;
                case 2:
                    ubahHarga();
                    break;
                case 3:
                    hapusMenu();
                    break;
                case 4:
                    tampilkanMenu();
                    break;
                case 5:
                    break;
                default:
                    System.out.println("Pilihan tidak tersedia.");
            }
        } while (pilih != 5);
    }

    // =============================
    //   TAMBAH MENU BARU
    // =============================
    static void tambahMenuBaru() {
        System.out.println("\n=== TAMBAH MENU BARU ===");

        System.out.print("Nama Menu: ");
        String nama = input.nextLine();
        System.out.print("Harga: ");
        double harga = input.nextDouble();
        input.nextLine();
        System.out.print("Kategori (makanan/minuman): ");
        String kategori = input.nextLine();

        daftarMenu[jumlahMenu++] = new Menu(nama, harga, kategori);
        System.out.println("Menu baru berhasil ditambahkan!");
    }

    // =============================
    //   UBAH HARGA MENU
    // =============================
    static void ubahHarga() {
        tampilkanMenu();

        System.out.print("Masukkan nomor menu yang ingin diubah: ");
        int nomor = input.nextInt() - 1;

        if (nomor < 0 || nomor >= jumlahMenu) {
            System.out.println("Menu tidak valid.");
            return;
        }

        System.out.print("Yakin ingin mengubah harga? (Ya/Tidak): ");
        input.nextLine();
        String konfirm = input.nextLine();

        if (konfirm.equalsIgnoreCase("Ya")) {
            System.out.print("Masukkan harga baru: ");
            daftarMenu[nomor].harga = input.nextDouble();
            System.out.println("Harga berhasil diubah!");
        } else {
            System.out.println("Perubahan dibatalkan.");
        }
    }

    // =============================
    //   HAPUS MENU
    // =============================
    static void hapusMenu() {
        tampilkanMenu();

        System.out.print("Masukkan nomor menu yang ingin dihapus: ");
        int nomor = input.nextInt() - 1;

        if (nomor < 0 || nomor >= jumlahMenu) {
            System.out.println("Menu tidak valid.");
            return;
        }

        System.out.print("Yakin ingin menghapus? (Ya/Tidak): ");
        input.nextLine();
        String konfirm = input.nextLine();

        if (konfirm.equalsIgnoreCase("Ya")) {
            for (int i = nomor; i < jumlahMenu - 1; i++) {
                daftarMenu[i] = daftarMenu[i + 1];
            }
            jumlahMenu--;
            System.out.println("Menu berhasil dihapus.");
        } else {
            System.out.println("Penghapusan dibatalkan.");
        }
    }

    // =============================
    //   TAMPILKAN MENU
    // =============================
    static void tampilkanMenu() {
        System.out.println("\n===== DAFTAR MENU =====");

        System.out.println("\n--- Makanan ---");
        for (int i = 0; i < jumlahMenu; i++) {
            if (daftarMenu[i].kategori.equals("makanan")) {
                System.out.println((i + 1) + ". " + daftarMenu[i].nama + " - Rp " + daftarMenu[i].harga);
            }
        }

        System.out.println("\n--- Minuman ---");
        for (int i = 0; i < jumlahMenu; i++) {
            if (daftarMenu[i].kategori.equals("minuman")) {
                System.out.println((i + 1) + ". " + daftarMenu[i].nama + " - Rp " + daftarMenu[i].harga);
            }
        }

        System.out.println();
    }
}
