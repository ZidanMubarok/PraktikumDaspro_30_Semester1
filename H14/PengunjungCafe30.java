package H14;

public class PengunjungCafe30 {

    static void daftarPengunjung(int nomorMeja, String... namaPengunjung) {
        System.out.println("Nomor Meja: " + nomorMeja);
        System.out.println("Daftar Nama Pengunjung:");
        for (String nama : namaPengunjung) {
            System.out.println("- " + nama);
        }
    }

    static int hitungTotalBelanja(int... harga) {
        int total = 0;
        for (int i = 0; i < harga.length; i++) {
            total += harga[i];
        }
        return total;
    }

    public static void main(String[] args) {
        System.out.println("Total 1 item : Rp" + hitungTotalBelanja(15000));
        System.out.println("Total 3 item : Rp" + hitungTotalBelanja(15000, 20000, 12000));
        System.out.println("Total 5 item : Rp" + hitungTotalBelanja(15000, 20000, 22000, 10000, 18000));
        // String[] tamu = { "Ali", "Budi", "Citra" };
        // int no = 1;
        // daftarPengunjung(no, tamu);
    }
}