package H13;

import java.util.Scanner;

public class TugasP13_30 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[][] survei = new int[10][6];
        double totalSemua = 0;

        for (int i = 0; i < survei.length; i++) {
            System.out.println("Responden ke-" + (i + 1));
            for (int j = 0; j < survei[i].length; j++) {
                do {
                    System.out.print("Masukkan nilai pertanyaan ke-" + (j + 1) + " (1-5): ");
                    survei[i][j] = sc.nextInt();

                    if (survei[i][j] < 1 || survei[i][j] > 5) {
                        System.out.println("Input tidak valid! Masukkan ulang (1-5)");
                    }
                } while (survei[i][j] < 1 || survei[i][j] > 5);
            }
            System.out.println();
        }

        System.out.println(" RATA-RATA TIAP RESPONDEN ");
        for (int i = 0; i < survei.length; i++) {
            double totalResp = 0;
            for (int j = 0; j < survei[i].length; j++) {
                totalResp = totalResp + survei[i][j];
            }
            double rataResp = totalResp / survei[i].length;
            totalSemua = totalSemua + totalResp;
            System.out.println("Rata-rata Responden ke-" + (i + 1) + ": " + rataResp);
        }
        System.out.println();

        System.out.println(" RATA-RATA TIAP PERTANYAAN ");
        for (int j = 0; j < survei[0].length; j++) {
            double totalTanya = 0;
            for (int i = 0; i < survei.length; i++) {
                totalTanya = totalTanya + survei[i][j];
            }
            double rataTanya = totalTanya / survei.length;
            System.out.println("Rata-rata Pertanyaan ke-" + (j + 1) + ": " + rataTanya);
        }
        System.out.println();

        double rataSemua = totalSemua / (survei.length * survei[0].length);
        System.out.println(" RATA-RATA KESELURUHAN ");
        System.out.println("Rata-rata Keseluruhan: " + rataSemua);
    }
}