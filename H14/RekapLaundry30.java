package H14;

import java.util.Scanner;

public class RekapLaundry30 {

    static void inputData(int[][] data, String[] layanan, int jumlahHari, Scanner sc) {
        for (int i = 0; i < layanan.length; i++) {
            System.out.println("\nInput berat cucian (kg) untuk layanan " + layanan[i] + ":");
            for (int j = 0; j < jumlahHari; j++) {
                int berat;
                do {
                    System.out.print("Hari ke-" + (j + 1) + ": ");
                    berat = sc.nextInt();
                    if (berat < 0) {
                        System.out.println("Berat cucian tidak boleh minus! Silakan masukkan ulang.");
                    }
                } while (berat < 0);
                data[i][j] = berat;
            }
        }
    }

    static void tampilTabel(int[][] data, String[] layanan, int[] harga, int jumlahHari) {
        System.out.println("\nRekap Berat Cucian (kg):");
        String header = "Layanan\t\tHarga/kg";
        for (int j = 0; j < jumlahHari; j++) {
            header += "\tHari ke-" + (j + 1);
        }
        System.out.println(header);

        for (int i = 0; i < layanan.length; i++) {
            String tabLayanan = layanan[i].length() < 8 ? "\t\t" : "\t";
            String baris = layanan[i] + tabLayanan + "Rp" + harga[i];
            for (int j = 0; j < jumlahHari; j++) {
                baris += "\t\t" + data[i][j];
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

    static void tampilPendapatan(int[][] data, String[] layanan, int[] harga, int jumlahHari) {
        int totalPendapatanKeseluruhan = 0;
        System.out.println("\nPendapatan per Layanan:");
        for (int i = 0; i < layanan.length; i++) {
            int beratLayanan = totalPerLayanan(data, i);
            int pendapatanLayanan = beratLayanan * harga[i];
            totalPendapatanKeseluruhan += pendapatanLayanan;
            System.out.println("- " + layanan[i] + " (" + beratLayanan + " kg): Rp" + pendapatanLayanan);
        }
        System.out.println("Total Pendapatan Selama " + jumlahHari + " Hari: Rp" + totalPendapatanKeseluruhan);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int jumlahLayanan, jumlahHari;

        do {
            System.out.print("Masukkan jumlah layanan: ");
            jumlahLayanan = sc.nextInt();
            if (jumlahLayanan <= 0) {
                System.out.println("Jumlah layanan harus lebih dari 0! Silakan masukkan ulang.");
            }
        } while (jumlahLayanan <= 0);

        do {
            System.out.print("Masukkan jumlah hari: ");
            jumlahHari = sc.nextInt();
            if (jumlahHari <= 0) {
                System.out.println("Jumlah hari harus lebih dari 0! Silakan masukkan ulang.");
            }
        } while (jumlahHari <= 0);
        sc.nextLine();

        String[] layanan = new String[jumlahLayanan];
        int[] harga = new int[jumlahLayanan];
        int[][] data = new int[jumlahLayanan][jumlahHari];

        for (int i = 0; i < jumlahLayanan; i++) {
            do {
                System.out.print("\nMasukkan nama layanan ke-" + (i + 1) + ": ");
                layanan[i] = sc.nextLine();
                if (layanan[i].trim().isEmpty()) {
                    System.out.println("Nama layanan tidak boleh kosong! Silakan masukkan ulang.");
                }
            } while (layanan[i].trim().isEmpty());

            do {
                System.out.print("Masukkan harga per kg untuk " + layanan[i] + ": ");
                harga[i] = sc.nextInt();
                if (harga[i] <= 0) {
                    System.out.println("Harga per kg harus lebih dari 0! Silakan masukkan ulang.");
                }
            } while (harga[i] <= 0);
            sc.nextLine();
        }

        inputData(data, layanan, jumlahHari, sc);
        tampilTabel(data, layanan, harga, jumlahHari);
        tampilLayananTertinggi(data, layanan);

        int idxHariSibuk = hariTersibuk(data);
        System.out.println("Hari tersibuk: Hari ke-" + (idxHariSibuk + 1));

        tampilPendapatan(data, layanan, harga, jumlahHari);
        sc.close();
    }
}