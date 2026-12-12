package H15;

import java.util.Scanner;

public class Pegawai_30 {
    public static int cariJamTerbanyak(int[] jamPegawai) {
        int max = jamPegawai[0];
        for (int i = 1; i < jamPegawai.length; i++) {
            if (jamPegawai[i] > max) {
                max = jamPegawai[i];
            }
        }
        return max;
    }

    public static String tentukanStatusLembur(int total) {
        String status;
        if (total > 40) {
            status = "LEMBUR";
        } else {
            status = "TIDAK LEMBUR";
        }
        return status;
    }

    public static void main(String[] args) {
        Scanner scInt = new Scanner(System.in);
        Scanner scNama = new Scanner(System.in);
        int jmlPegawai, i, j, totalJam, jamMax, maxHari, hariTertinggi;
        int[] totalPerHari = new int[5];
        String statusLembur;
        do {
            System.out.print("Masukkan jumlah pegawai :");
            jmlPegawai = scInt.nextInt();
            if (jmlPegawai < 1) {
                System.out.println("Jumlah pegawai min 1");
            }
        } while (jmlPegawai < 1);

        String[] nama = new String[jmlPegawai];
        int[][] jamKerja = new int[jmlPegawai][5];
        for (i = 0; i < jmlPegawai; i++) {
            do {
                System.out.print("Masukkan nama pegawai ke-" + (i + 1) + " :");
                nama[i] = scNama.nextLine();
                if (nama[i] == "") {
                    System.out.println("Nama tidak boleh kosong. Ulangi !");
                }
            } while (nama[i] == "");
            totalJam = 0;
            for (j = 0; j < jamKerja[0].length; j++) {
                do {
                    System.out.print("Masukkan jam kerja hari ke-" + (j + 1) + " : ");
                    jamKerja[i][j] = scInt.nextInt();
                    if (jamKerja[i][j] < 0 || jamKerja[i][j] > 12) {
                        System.out.println("Jam kerja tidak valid! (0-12) !");
                    }
                } while (jamKerja[i][j] < 0 || jamKerja[i][j] > 12);
                totalJam += jamKerja[i][j];
                totalPerHari[j] += jamKerja[i][j];
            }
            // Panggil fungsi
            jamMax = cariJamTerbanyak(jamKerja[i]);
            statusLembur = tentukanStatusLembur(totalJam);

            System.out.println();
            System.out.println(nama[i] + " Jam terbanyakanya : " + jamMax + " Jam");
            System.out.println("Status lemburnya              : " + statusLembur);
            System.out.println();

        }
        maxHari = -1;
        hariTertinggi = 1;
        for (int k = 0; k < jamKerja[0].length; k++) {
            System.out.println("Total hari ke-" + (k + 1) + " :" + totalPerHari[k]);
            if (totalPerHari[k] > maxHari) {
                maxHari = totalPerHari[k];
                hariTertinggi = k + 1;
            }
        }
        System.out.println("Hari Total Jam Tertinggi Hari ke-" + hariTertinggi);
        System.out.println();
        System.out.println();
    }
}
