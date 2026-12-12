package H15;

import java.util.Scanner;

public class NilaiMhs30 {
    public static double hitungNilaiAkhir(double kuis, double uts, double uas, double rataTugas) {
        double hasilNA;
        hasilNA = (kuis * 0.35) + (uts * 0.15) + (uas * .3) + (rataTugas * 0.2);
        return hasilNA;
    }

    public static String tentukanStatus(double na) {
        String status;
        if (na > 50) {
            status = "LULUS";
        } else {
            status = "TIDAK LULUS";
        }
        return status;
    }

    public static void main(String[] args) {
        Scanner scChar = new Scanner(System.in);
        Scanner scDb = new Scanner(System.in);
        Scanner scStr = new Scanner(System.in);
        double kuis, uts, uas, totalTugas, rataTugas, na;
        String nama, status;
        char lanjut;
        double[] tugas = new double[5];
        int jmlMhs, jmlLulus, jmlTidakLulus;

        jmlMhs = 0;
        jmlLulus = 0;
        jmlTidakLulus = 0;

        do {
            do {
                System.out.print("Masukkan nama mahasiswa : ");
                nama = scStr.nextLine();
                // if (nama.equals("")) {
                if (nama == "") {
                    System.out.println("Nama harus diisi ! Ulangi !");
                }
            } while (nama.equals(""));
            do {
                System.out.print("Masukkan nilai kuis(0-100) : ");
                kuis = scDb.nextDouble();
                if (kuis < 0 || kuis > 100) {
                    System.out.println("Nilai kusi tidak valid. Ulangi !");
                }
            } while (kuis < 0 || kuis > 100);
            do {
                System.out.print("Masukkan nilai UTS(0-100) : ");
                uts = scDb.nextDouble();
                if (uts < 0 || uts > 100) {
                    System.out.println("Nilai UTS tidak valid. Ulangi !");
                }
            } while (uts < 0 || uts > 100);
            do {
                System.out.print("Masukkan nilai UAS(0-100) : ");
                uas = scDb.nextDouble();
                if (uas < 0 || uas > 100) {
                    System.out.println("Nilai UAS tidak valid. Ulangi !");
                }
            } while (uas < 0 || uas > 100);
            totalTugas = 0;
            for (int i = 0; i < tugas.length; i++) {
                do {
                    System.out.print("Masukkan nilai tugas ke-" + (i + 1) + "(0-100) : ");
                    tugas[i] = scDb.nextDouble();
                    if (tugas[i] < 0 || tugas[i] > 100) {
                        System.out.println("Nilai tugas tidak valid. Ulangi !");
                    }
                } while (tugas[i] < 0 || tugas[i] > 100);
                totalTugas += tugas[i];
            }
            rataTugas = totalTugas / tugas.length;
            na = hitungNilaiAkhir(kuis, uts, uas, rataTugas);
            status = tentukanStatus(na);
            jmlMhs++;
            if (status.equals("LULUS")) {
                jmlLulus++;
            } else {
                jmlTidakLulus++;
            }

            System.out.println();
            System.out.println("Nilai akhir dari " + nama + " : " + na + "| Status: " + status);
            System.out.println();
            System.out.print("Tambah mahasiswa (y/t):");
            lanjut = scChar.next().charAt(0);
        } while (lanjut == 'y' || lanjut == 'Y');

        System.out.println("=== Rekap Nilai Mahasiswa ===");
        System.out.println("Jumlah mahasiswa    : " + jmlMhs);
        System.out.println("Jumlah Lulus        : " + jmlLulus);
        System.out.println("Jumlah Tidak Lulus  : " + jmlTidakLulus);
    }
}
