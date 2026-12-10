package H14;

import java.util.Scanner;

public class Kafe30 {

    public static void Menu(String namaPelanggan, boolean isMember, int jamKunjung) {
        System.out.println();
        System.out.println("Selamat datang, " + namaPelanggan + "!");

        if (isMember) {
            System.out.println("Anda adalah member, dapatkan diskon 10% untuk setiap pembelian!");
        }

        if (jamKunjung >= 14 && jamKunjung <= 16) {
            System.out.println("Happy Hour! Diskom 20% untuk semua minuman");
        }

        System.out.println("===== MENU RESTO KAFE =====");
        System.out.println("1. Kopi Hitam - Rp 15,000");
        System.out.println("2. Cappuccino - Rp 20,000");
        System.out.println("3. Latte - Rp 22,000");
        System.out.println("4. Teh Tarik - Rp 12,000");
        System.out.println("5. Roti Bakar - Rp 10,000");
        System.out.println("6. Mie Goreng - Rp 18,000");
        System.out.println("===========================");
        System.out.println("Silakan pilih menu yang Anda inginkan.");
    }

    public static int hitungTotalHarga30(int noMenu, int banyakItem) {
        int[] hargaItems = { 15000, 20000, 22000, 12000, 10000, 18000 };

        int hargaTotal = hargaItems[noMenu - 1] * banyakItem;
        return hargaTotal;
    }

    public static int hitungDiskon(int total, String kodePromo, boolean isMember) {
        int diskonPromo = 0;
        int diskonMember = 0;

        if (kodePromo.equals("DISKON50")) {
            diskonPromo = (total * 50) / 100;
        } else if (kodePromo.equals("DISKON30")) {
            diskonPromo = (total * 30) / 100;
        } else {
            System.out.println("Kode promo invalid !");
        }

        if (isMember) {
            diskonMember = (total * 10) / 100;
        }

        return diskonPromo + diskonMember;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan nama pelanggan: ");
        String nama = sc.nextLine();

        System.out.print("Apakah member (y/n)? : ");
        String statusMember = sc.nextLine();
        boolean isMember = statusMember.equalsIgnoreCase("y");

        System.out.print("Masukkan jam kunjung (0-23): ");
        int jam = sc.nextInt();
        Menu(nama, isMember, jam);

        int totalKeseluruhan = 0;
        String lanjutPesan = "y";

        while (lanjutPesan.equalsIgnoreCase("y")) {
            System.out.print("\nMasukkan nomor menu yang ingin Anda pesan: ");
            int noMenu = sc.nextInt();

            // Validasi nomor menu harus 1 sampai 6
            if (noMenu < 1 || noMenu > 6) {
                System.out.println("Menu tidak tersedia.No menu (1-6) !");
                continue;
            }

            System.out.print("Masukkan jumlah item yang ingin dipesan : ");
            int jmlItem = sc.nextInt();

            int totalPerMenu = hitungTotalHarga30(noMenu, jmlItem);

            totalKeseluruhan += totalPerMenu;
            System.out.print("Apakah ingin memesan menu lain? (y/n): ");
            lanjutPesan = sc.next();
        }

        System.out.print("Masukkan kode promo : ");
        String kodePromo = sc.next();

        double besarDiskon = hitungDiskon(totalKeseluruhan, kodePromo, isMember);
        double totalAkhir = totalKeseluruhan - besarDiskon;

        System.out.println("Rincian Pembayaran : ");
        System.out.println("Total harga  : Rp." + totalKeseluruhan);
        System.out.println("Besar diskon : Rp." + besarDiskon);
        System.out.println("Total bayar  : Rp." + totalAkhir);

        sc.close();
    }
}