package H14;

import java.util.Scanner;

public class BankSampah30 {

    static double[] inputSetoran(int n) {
        Scanner sc = new Scanner(System.in);
        double[] setoran = new double[n];
        for (int i = 0; i < n; i++) {
            double berat;
            do {
                System.out.print("Masukkan berat setoran nasabah ke-" + (i + 1) + " (kg): ");
                berat = sc.nextDouble();
                if (berat < 0) {
                    System.out.println("Berat setoran tidak boleh minus! Silakan masukkan ulang.");
                }
            } while (berat < 0);
            setoran[i] = berat;
        }
        return setoran;
    }

    static void tampilSetoran(double[] setoran) {
        System.out.println("\n=== DAFTAR BERAT SETORAN NASABAH ===");
        for (int i = 0; i < setoran.length; i++) {
            System.out.println("Nasabah ke-" + (i + 1) + ": " + setoran[i] + " kg");
        }
    }

    static double totalSetoran(double[] setoran) {
        double total = 0;
        for (double berat : setoran) {
            total += berat;
        }
        return total;
    }

    static double hitungSaldo(double berat, double hargaPerKg) {
        return berat * hargaPerKg;
    }

    static int nasabahTerbanyak(double[] setoran) {
        int idxMax = 0;
        for (int i = 1; i < setoran.length; i++) {
            if (setoran[i] > setoran[idxMax]) {
                idxMax = i;
            }
        }
        return idxMax;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n;

        do {
            System.out.print("Masukkan jumlah nasabah (N): ");
            n = sc.nextInt();
            if (n <= 0) {
                System.out.println("Jumlah nasabah tidak boleh minus atau nol! Silakan masukkan ulang.");
            }
        } while (n <= 0);

        double[] dataSetoran = inputSetoran(n);
        tampilSetoran(dataSetoran);

        double total = totalSetoran(dataSetoran);
        System.out.println("\nTotal berat setoran seluruh nasabah: " + total + " kg");

        System.out.println("\n=== SALDO SETIAP NASABAH (Rp3.000/kg) ===");
        double hargaPerKg = 3000;
        for (int i = 0; i < dataSetoran.length; i++) {
            double saldo = hitungSaldo(dataSetoran[i], hargaPerKg);
            System.out.println("Nasabah ke-" + (i + 1) + ": Rp." + saldo);
        }

        int idxTerbanyak = nasabahTerbanyak(dataSetoran);
        System.out.println("\nNasabah dengan setoran terbanyak: Nasabah ke-" + (idxTerbanyak + 1)
                + " (" + dataSetoran[idxTerbanyak] + " kg)");
    }
}