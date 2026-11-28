import java.util.Scanner;

public class RekapLaundry10 {
    static String[] namaLayanan = {
        "Cuci Kering",
        "Cuci Setrika",
        "Setrika Saja",
        "Express"
    };
    static int[] hargaPerKg = {
        6000, 8000, 5000, 12000
    };
    static String[] namaHari = {
        "Senin", "Selasa", "Rabu", "Kamis", "Jumat", "Sabtu"
    };
    static int[][] inputData(Scanner input) {
        int[][] data = new int[4][6];

        for (int i = 0; i < data.length; i++) {
            System.out.println("\nLayanan: " + namaLayanan[i]);
            for (int j = 0; j < data[i].length; j++) {
                System.out.print("Berat hari " + namaHari[j] + ": ");
                data[i][j] = input.nextInt();
            }
        }
        return data;
    }
    static void tampilData(int[][] data) {
        System.out.println("\n================ REKAP BERAT CUCIAN ================");
        System.out.printf("%-16s %-12s", "Layanan", "Harga/kg");

        for (String hari : namaHari) {
            System.out.printf("%-9s", hari);
        }
        System.out.println();

        for (int i = 0; i < data.length; i++) {
            System.out.printf("%-16s Rp%-10d",
                    namaLayanan[i], hargaPerKg[i]);
            for (int j = 0; j < data[i].length; j++) {
                System.out.printf("%-9d", data[i][j]);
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
    static void layananTerbanyak(int[][] data) {
        int indeksTerbesar = 0;

        for (int i = 1; i < data.length; i++) {

            if (totalPerLayanan(data, i) >
                    totalPerLayanan(data, indeksTerbesar)) {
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
    static void tampilPendapatan(int[][] data) {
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
        int[][] data = inputData(input);
        tampilData(data);
        System.out.println("\n========== TOTAL BERAT PER LAYANAN ==========");

        for (int i = 0; i < data.length; i++) {
            System.out.println(namaLayanan[i] + ": "
                    + totalPerLayanan(data, i) + " kg");
        }
        layananTerbanyak(data);
        int indeksHari = hariTersibuk(data);
        System.out.println("\nHari tersibuk: " + namaHari[indeksHari]);
        tampilPendapatan(data);

        input.close();
    }
}