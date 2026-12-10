package H14;

import java.util.Scanner;

public class TabungKerucut30 {

    static double luasLingkaran(double r) {
        return 3.14 * r * r;
    }

    static double volumeTabung(double r, double t) {
        return luasLingkaran(r) * t;
    }

    static double luasPermukaanTabung(double r, double t) {
        return (2 * luasLingkaran(r)) + (2 * 3.14 * r * t);
    }

    static double volumeKerucut(double r, double t) {
        return volumeTabung(r, t) / 3.0;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int pilihan;

        do {
            System.out.println("\n=== MENU BANGUN RUANG (ABSEN GANJIL) ===");
            System.out.println("1. Hitung Luas Lingkaran");
            System.out.println("2. Hitung Volume Tabung");
            System.out.println("3. Hitung Luas Permukaan Tabung");
            System.out.println("4. Hitung Volume Kerucut");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu (0-4): ");
            pilihan = sc.nextInt();

            if (pilihan >= 1 && pilihan <= 4) {
                System.out.print("Masukkan jari-jari (r): ");
                double r = sc.nextDouble();

                if (pilihan == 1) {
                    System.out.println("Luas Lingkaran = " + luasLingkaran(r));
                } else {
                    System.out.print("Masukkan tinggi (t): ");
                    double t = sc.nextDouble();

                    if (pilihan == 2) {
                        System.out.println("Volume Tabung = " + volumeTabung(r, t));
                    } else if (pilihan == 3) {
                        System.out.println("Luas Permukaan Tabung = " + luasPermukaanTabung(r, t));
                    } else if (pilihan == 4) {
                        System.out.println("Volume Kerucut = " + volumeKerucut(r, t));
                    }
                }
            } else if (pilihan != 0) {
                System.out.println("Pilihan tidak valid!");
            }
        } while (pilihan != 0);

        System.out.println("Program selesai.");
    }
}