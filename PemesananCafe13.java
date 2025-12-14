import java.util.Scanner;

public class PemesananCafe13 {

    static String[] daftarMenu = {"Kopi Hitam", "Latte", "Teh Tarik", "Mie Goreng"};
    static int[] daftarHarga = {15000, 22000, 12000, 18000};

    static String[] namaPelangganData = new String[100];
    static int[] nomorMejaData = new int[100];
    static int[][] jumlahPerItemData = new int[100][4];
    static int[] totalHargaData = new int[100];

    static int jumlahPesanan = 0;
    static Scanner sc = new Scanner(System.in);

    static void tampilMenuUtama() {
        System.out.println("===== MENU UTAMA =====");
        System.out.println("1. Tambahkan Pesanan");
        System.out.println("2. Tampilkan Daftar Pesanan");
        System.out.println("3. Laporan");
        System.out.println("4. Keluar");
    }

    static void tampilMenuKafe() {
        System.out.println("\n===== MENU KAFE =====");
        for (int i = 0; i < daftarMenu.length; i++) {
            System.out.println((i + 1) + ". " + daftarMenu[i] + " - Rp " + daftarHarga[i]);
        }
        System.out.println("0. Selesai");
    }

    static boolean cekNomorMeja(int nomorMeja) {
        for (int i = 0; i < jumlahPesanan; i++) {
            if (nomorMejaData[i] == nomorMeja) {
                return true;
            }
        }
        return false;
    }

    static void tampilDaftarPesanan() {
        System.out.println("\n===== DAFTAR PESANAN =====");

        if (jumlahPesanan == 0) {
            System.out.println("Belum ada pesanan.\n");
            return;
        }

        for (int i = 0; i < jumlahPesanan; i++) {
            System.out.println("Nama Pelanggan : " + namaPelangganData[i]);
            System.out.println("Nomor Meja     : " + nomorMejaData[i]);
            System.out.println("Pesanan:");
            for (int j = 0; j < 4; j++) {
                if (jumlahPerItemData[i][j] > 0) {
                    System.out.println("- " + daftarMenu[j] + " x " + jumlahPerItemData[i][j]);
                }
            }
            System.out.println("Total Harga    : Rp " + totalHargaData[i]);
            System.out.println("-------------------------");
        }
    }

    static void tampilLaporan() {
        System.out.println("\n===== LAPORAN =====");

        if (jumlahPesanan == 0) {
            System.out.println("Belum ada pesanan.\n");
            return;
        }

        int totalPendapatan = 0;
        int[] totalPenjualan = new int[4];

        for (int i = 0; i < jumlahPesanan; i++) {
            totalPendapatan += totalHargaData[i];
            for (int j = 0; j < 4; j++) {
                totalPenjualan[j] += jumlahPerItemData[i][j];
            }
        }

        System.out.println("Total Pendapatan: Rp " + totalPendapatan);
        System.out.println("\nPenjualan Setiap Menu:");
        for (int i = 0; i < 4; i++) {
            System.out.println(daftarMenu[i] + ": " + totalPenjualan[i] + " porsi");
        }

        int maxIndex = 0;
        for (int i = 1; i < 4; i++) {
            if (totalPenjualan[i] > totalPenjualan[maxIndex]) {
                maxIndex = i;
            }
        }

        System.out.println("\nMenu Paling Laris: " + daftarMenu[maxIndex]);
        System.out.println();
    }

    public static void main(String[] args) {
        int pilihan;

        do {
            tampilMenuUtama();
            System.out.print("Pilih menu: ");
            pilihan = sc.nextInt();
            sc.nextLine();

            switch (pilihan) {
                case 1:
                    System.out.print("Masukkan nama pelanggan: ");
                    String namaPelanggan = sc.nextLine();

                    System.out.print("Masukkan nomor meja: ");
                    int nomorMeja = sc.nextInt();

                    if (cekNomorMeja(nomorMeja)) {
                        System.out.println("Nomor meja sudah digunakan.\n");
                        break;
                    }

                    int[] jumlahPerItem = new int[4];
                    int totalHarga = 0;

                    while (true) {
                        tampilMenuKafe();
                        System.out.print("Pilih menu: ");
                        int menu = sc.nextInt();

                        if (menu == 0) break;

                        if (menu >= 1 && menu <= 4) {
                            System.out.print("Jumlah: ");
                            int jumlah = sc.nextInt();
                            jumlahPerItem[menu - 1] += jumlah;
                            totalHarga += daftarHarga[menu - 1] * jumlah;
                        } else {
                            System.out.println("Menu tidak valid.");
                        }
                    }

                    namaPelangganData[jumlahPesanan] = namaPelanggan;
                    nomorMejaData[jumlahPesanan] = nomorMeja;
                    jumlahPerItemData[jumlahPesanan] = jumlahPerItem;
                    totalHargaData[jumlahPesanan] = totalHarga;
                    jumlahPesanan++;

                    System.out.println("Pesanan berhasil ditambahkan.");
                    System.out.println("Total harga: Rp " + totalHarga + "\n");
                    break;

                case 2:
                    tampilDaftarPesanan();
                    break;

                case 3:
                    tampilLaporan();
                    break;

                case 4:
                    System.out.println("Terima kasih telah menggunakan aplikasi.");
                    break;

                default:
                    System.out.println("Pilihan tidak valid.\n");
            }
        } while (pilihan != 4);

        sc.close();
    }
}