
public class HitungBalok10 {
    static int hitungLuas(int pjg, int lb) {
        int luas = pjg * lb;
        return luas;
    }
    static int hitungVolume(int tinggi, int a, int b) {
        int volume = hitungLuas(a, b) * tinggi;
        return volume;
    }
    static int hitungLuasPermukaanBalok(int p, int l, int t) {
        int luasPermukaan = 2 * (hitungLuas(p, l) + hitungLuas(p, t) + hitungLuas(l, t));
        return luasPermukaan;
    }
    public static void main(String[] args) {

        System.out.println("===== BALOK 1 =====");
        System.out.println("Luas Permukaan: " +
        hitungLuasPermukaanBalok(4, 3, 5));
        System.out.println("Volume: " + hitungVolume(5, 4, 3));

        System.out.println("\n===== BALOK 2 =====");
        System.out.println("Luas Permukaan: " +
        hitungLuasPermukaanBalok(6, 4, 3));
        System.out.println("Volume: " + hitungVolume(3, 6, 4));

        System.out.println("\n===== BALOK 3 =====");
        System.out.println("Luas Permukaan: " +
        hitungLuasPermukaanBalok(5, 2, 4));
        System.out.println("Volume: " + hitungVolume(4, 5, 2));
    }
}