public class PengunjungCafe10 {
    public static int hitungTotalBelanja(int... harga) {
        int total = 0;
        for (int nilai : harga) {
            total += nilai;
        }
        return total;
    }

    public static void main(String[] args) {
        int total1 = hitungTotalBelanja(10000);
        int total3 = hitungTotalBelanja(10000, 15000, 20000);
        int total5 = hitungTotalBelanja(10000, 15000, 20000, 5000, 25000);

        System.out.println("Total belanja 1 argumen: Rp" + total1);
        System.out.println("Total belanja 3 argumen: Rp" + total3);
        System.out.println("Total belanja 5 argumen: Rp" + total5);
    }
}