package H14;

public class Kafe30 {

    static int jumlahMenu() {
        return 6;
    }

    public static void Menu(String namaPelanngan, boolean isMember) {
        System.out.println("Selamat datang. " + namaPelanngan + " !");
        if (isMember) {
            System.out.println("Anda adlah member. Dapatkan diskon 10% setipa pembelian!");
        }
        System.out.println("==== MENU RESTO KAFE ====");
        System.out.println("1. Kopi Hitam - Rp.15.000");
        System.out.println("2. Capucino - Rp.20.000");
        System.out.println("3. latte - Rp.22.000 ");
        System.out.println("4. Teh Tarik - Rp.12.000");
        System.out.println("5. Roti Bakar - Rp.10.000");
        System.out.println("6. Mie Goreng - Rp.18.000");
        System.out.println("==========================");
        System.out.println("Silakan pilih menu yang anda inginkan.");
    }

    public static void main(String[] args) {
        Menu("Budi", false);
        System.out.println();
        System.out.println("Jumlah menu yang ada di kafe : " + jumlahMenu());
    }

}
