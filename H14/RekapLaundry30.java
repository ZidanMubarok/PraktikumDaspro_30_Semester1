package H14;

import java.util.Scanner;

public class RekapLaundry30 {

    static void inputData(int[][] data, String[] layanan, String[] hari) {
        Scanner sc = new Scanner(System.in);
        for (int i = 0; i < layanan.length; i++) {
            System.out.println("\nInput berat cucian (kg) untuk layanan " + layanan[i] + ":");
            for (int j = 0; j < hari.length; j++) {
                int berat;
                do {
                    System.out.print(hari[j] + ": ");
                    berat = sc.nextInt();
                    if (berat < 0) {
                        System.out.println("Berat cucian tidak boleh minus! Silakan masukkan ulang.");
                    }
                } while (berat < 0);
                data[i][j] = berat;
            }
        }
    }

    static void tampilTabel(int[][] data, String[] layanan, int[] harga, String[] hari) {
        System.out.println("\nRekap Berat Cucian (kg):");
        String header = "Layanan\t\tHarga/kg";
        for (int j = 0; j < hari.length; j++) {
            header += "\t" + hari[j];
        }
        System.out.println(header);

        for (int i = 0; i < layanan.length; i++) {
            String tabLayanan = layanan[i].length() < 8 ? "\t\t" : "\t";
            String baris = layanan[i] + tabLayanan + "Rp" + harga[i] + "\t";
            for (int j = 0; j < hari.length; j++) {
                baris += "\t" + data[i][j];
            }
            System.out.println(baris);
        }
    }

    static int totalPerLayanan(int[][] data, int idxLayanan) {
        int total = 0;
        for (int j = 0; j < data[idxLayanan].length; j++) {
            total += data[idxLayanan][j];
        }
        return total;
    }

    static void tampilLayananTertinggi(int[][] data, String[] layanan) {
        int idxMax = 0;
        int maxBerat = totalPerLayanan(data, 0);

        for (int i = 1; i < layanan.length; i++) {
            int totalSekarang = totalPerLayanan(data, i);
            if (totalSekarang > maxBerat) {
                maxBerat = totalSekarang;
                idxMax = i;
            }
        }
        System.out.println("\nLayanan dengan total berat tertinggi: " + layanan[idxMax] + " (" + maxBerat + " kg)");
    }

    static int hariTersibuk(int[][] data) {
        int idxHariMax = 0;
        int maxBeratHari = 0;

        for (int j = 0; j < data[0].length; j++) {
            int totalHari = 0;
            for (int i = 0; i < data.length; i++) {
                totalHari += data[i][j];
            }
            if (j == 0 || totalHari > maxBeratHari) {
                maxBeratHari = totalHari;
                idxHariMax = j;
            }
        }
        return idxHariMax;
    }

    static void tampilPendapatan(int[][] data, String[] layanan, int[] harga) {
        int totalPendapatanKeseluruhan = 0;
        System.out.println("\nPendapatan per Layanan:");
        for (int i = 0; i < layanan.length; i++) {
            int beratLayanan = totalPerLayanan(data, i);
            int pendapatanLayanan = beratLayanan * harga[i];
            totalPendapatanKeseluruhan += pendapatanLayanan;
            System.out.println("- " + layanan[i] + " (" + beratLayanan + " kg): Rp" + pendapatanLayanan);
        }
        System.out.println("Total Pendapatan Selama 6 Hari: Rp" + totalPendapatanKeseluruhan);
    }

    public static void main(String[] args) {
        String[] layanan = { "Cuci Kering", "Cuci Setrika", "Setrika Saja", "Express" };
        int[] harga = { 6000, 8000, 5000, 12000 };
        String[] hari = { "Senin", "Selasa", "Rabu", "Kamis", "Jumat", "Sabtu" };
        int[][] data = new int[layanan.length][hari.length];

        inputData(data, layanan, hari);
        tampilTabel(data, layanan, harga, hari);
        tampilLayananTertinggi(data, layanan);

        int idxHariSibuk = hariTersibuk(data);
        System.out.println("Hari tersibuk: " + hari[idxHariSibuk]);

        tampilPendapatan(data, layanan, harga);
    }
}