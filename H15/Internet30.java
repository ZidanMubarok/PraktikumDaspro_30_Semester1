package H15;

import java.util.Scanner;

public class Internet30 {

    public static double hitungRataRata(double[] data, int gagal) {
        double total = 0, rataRata = 0;
        int i = 0, jmBehasil;
        if (gagal == 5) {
            rataRata = 0;
        } else {
            for (i = 0; i < data.length; i++) {
                total += data[i];
            }
            jmBehasil = 5 - gagal;
            rataRata = total / jmBehasil;
        }
        return rataRata;
    }

    public static String tentukanStatus(double rata) {
        String status;
        if (rata >= 20) {
            status = "Layak";
        } else {
            status = "Tidak Layak";
        }
        return status;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double[] hasilUji = new double[5];
        int jmlGagal = 0;
        double rataRata;
        String status;
        for (int i = 0; i < 5; i++) {
            do {
                System.out.print("Uji ke -" + (i + 1) + "(Mbps) : ");
                hasilUji[i] = sc.nextDouble();
                if (hasilUji[i] < 0) {
                    System.out.println("Hasil uji tidak valid. Ulangi !");
                }
            } while (hasilUji[i] < 0);
            if (hasilUji[i] == 0) {
                jmlGagal++;
            }
        }
        rataRata = hitungRataRata(hasilUji, jmlGagal);
        status = tentukanStatus(rataRata);

        System.out.println();
        System.out.println("== Hasil Uji Kecepatan Internet ==");
        System.out.println("Uji gagal                   : " + jmlGagal);
        System.out.println("Rata - rata Uji Berhasil    : " + rataRata);
        System.out.println("Status                      : " + status);
    }
}