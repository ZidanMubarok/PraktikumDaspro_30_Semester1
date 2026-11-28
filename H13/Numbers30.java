package H13;

import java.util.Scanner;
import java.util.Arrays;

public class Numbers30 {
    public static void main(String[] args) {
        int[][] myNumbers = new int[3][];
        myNumbers[0] = new int[5];
        myNumbers[1] = new int[3];
        myNumbers[2] = new int[1];

        for (int i = 0; i < myNumbers.length; i++) {
            System.out.println(Arrays.deepToString(myNumbers));
        }

        for (int i = 0; i < myNumbers.length; i++) {
            System.out.println("Panjang baris ke-" + (i + 1) + ": " + myNumbers[i].length);
        }
        System.out.println("Sebelum modifikasi myNumbers[0]:");
        System.out.println("Panjang myNumbers (jumlah baris): " + myNumbers.length);
        System.out.println("Panjang myNumbers[0] (kolom baris ke-1): " + myNumbers[0].length);
        myNumbers[0] = new int[7];
        System.out.println();
        System.out.println("Setelah modifikasi myNumbers[0]:");
        System.out.println("Panjang myNumbers (jumlah baris): " + myNumbers.length);
        System.out.println("Panjang myNumbers[0] (kolom baris ke-1): " + myNumbers[0].length);
    }
}
