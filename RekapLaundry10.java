import java.util.Scanner;

public class RekapLaundry10 {
    static int[][] inputData(Scanner input, String[] namaLayanan, int jumlahHari) {
        int[][] data = new int[namaLayanan.length][jumlahHari];

        for (int i = 0; i < namaLayanan.length; i++) {
            System.out.println("\nLayanan: " + namaLayanan[i]);

            for (int j = 0; j < jumlahHari; j++) {
                System.out.print("Berat hari ke-" + (j + 1) + ": ");
                data[i][j] = input.nextInt();
            }
        }
        return data;
    }
    static void tampilData(int[][] data, String[] namaLayanan, int[] hargaPerKg) {
        System.out.println("\n================ REKAP BERAT CUCIAN ================");
        System.out.printf("%-18s %-12s", "Layanan", "Harga/kg");

        for (int j = 0; j < data[0].length; j++) {
            System.out.printf("%-12s", "Hari ke-" + (j + 1));
        }
        System.out.println();

        for (int i = 0; i < data.length; i++) {
            System.out.printf("%-18s Rp%-10d", namaLayanan[i], hargaPerKg[i]);

            for (int j = 0; j < data[i].length; j++) {
                System.out.printf("%-12d", data[i][j]);
            }
            System.out.println();
        }
    }
    static int totalPerLayanan(int[][] data, int idxLayanan) {
        int total = 0;

        for (int j = 0; j < data[idxLayanan].length; j++) {
            total += data[idxLayanan][j];
        }
        return total;
    }
    static void layananTerbanyak(int[][] data, String[] namaLayanan) {
        int indeksTerbesar = 0;

        for (int i = 1; i < data.length; i++) {
            if (totalPerLayanan(data, i) > totalPerLayanan(data, indeksTerbesar)) {
                indeksTerbesar = i;
            }
        }
        System.out.println("\nLayanan dengan berat cucian tertinggi: " + namaLayanan[indeksTerbesar]);
        System.out.println("Total berat: " + totalPerLayanan(data, indeksTerbesar) + " kg");
    }
    static int hariTersibuk(int[][] data) {
        int indeksHari = 0;
        int totalTerbesar = 0;

        for (int j = 0; j < data[0].length; j++) {
            int totalHari = 0;

            for (int i = 0; i < data.length; i++) {
                totalHari += data[i][j];
            }
            if (totalHari > totalTerbesar) {
                totalTerbesar = totalHari;
                indeksHari = j;
            }
        }
        return indeksHari;
    }
    static void tampilPendapatan(int[][] data, String[] namaLayanan, int[] hargaPerKg) {
        long totalPendapatan = 0;
        System.out.println("\n========== PENDAPATAN LAUNDRY ==========");

        for (int i = 0; i < data.length; i++) {
            int totalBerat = totalPerLayanan(data, i);
            long pendapatan = (long) totalBerat * hargaPerKg[i];
            System.out.println(namaLayanan[i] + ": Rp" + pendapatan);
            totalPendapatan += pendapatan;
        }
        System.out.println("----------------------------------------");
        System.out.println("Total pendapatan: Rp" + totalPendapatan);
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan jumlah layanan: ");
        int jumlahLayanan = input.nextInt();
        System.out.print("Masukkan jumlah hari: ");
        int jumlahHari = input.nextInt();
        String[] namaLayanan = new String[jumlahLayanan];
        int[] hargaPerKg = new int[jumlahLayanan];

        for (int i = 0; i < jumlahLayanan; i++) {
            System.out.print("\nMasukkan nama layanan ke-" + (i + 1) + ": ");
            namaLayanan[i] = input.next();
            System.out.print("Masukkan harga per kg: ");
            hargaPerKg[i] = input.nextInt();
        }
        int[][] data = inputData(input, namaLayanan, jumlahHari);
        tampilData(data, namaLayanan, hargaPerKg);
        System.out.println("\n========== TOTAL BERAT PER LAYANAN ==========");

        for (int i = 0; i < jumlahLayanan; i++) {
            System.out.println(namaLayanan[i] + ": "
                    + totalPerLayanan(data, i) + " kg");
        }
        layananTerbanyak(data, namaLayanan);
        int indeksHari = hariTersibuk(data);
        System.out.println("\nHari tersibuk: Hari ke-" + (indeksHari + 1));
        tampilPendapatan(data, namaLayanan, hargaPerKg);

        input.close();
    }
}