package Jobsheet11;

import java.util.Scanner;

public class Kafe10 {
    public static void Menu(String namaPelanggan, boolean isMember) {
        System.out.println("Selamat datang, " + namaPelanggan + "!");

        if (isMember) {
            System.out.println("Anda adalah member, dapatkan diskon 10% untuk setiap pembelian!");
        }

        System.out.println("===== MENU RESTO KAFE =====");
        System.out.println("1. Kopi Hitam - Rp 15,000");
        System.out.println("2. Cappuccino - Rp 20,000");
        System.out.println("3. Latte - Rp 22,000");
        System.out.println("4. Teh Tarik - Rp 12,000");
        System.out.println("5. Roti Bakar - Rp 10,000");
        System.out.println("6. Mie Goreng - Rp 18,000");
        System.out.println("==========================");
        System.out.println("Silakan pilih menu yang Anda inginkan.");
    }
    public static int hitungTotalHarga10(int pilihanMenu, int banyakItem) {
        int[] hargaItems = {15000, 20000, 22000, 12000, 10000, 18000};
        int hargaTotal = hargaItems[pilihanMenu - 1] * banyakItem;
        return hargaTotal;
    }
    public static int hitungDiskon(int total, String kodePromo, boolean isMember) {
        int persenDiskon = 0;

        if (kodePromo.equalsIgnoreCase("DISKON50")) {
            persenDiskon = 50;
        } else if (kodePromo.equalsIgnoreCase("DISKON30")) {
            persenDiskon = 30;
        } else {
            System.out.println("Kode promo invalid");
        }
        if (isMember) {
            persenDiskon += 10;
        }
        int nominalDiskon = total * persenDiskon / 100;
        return nominalDiskon;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan nama pelanggan: ");
        String nama = sc.nextLine();
        System.out.print("Apakah Anda member? (y/n): ");
        String status = sc.nextLine();
        boolean isMember = status.equalsIgnoreCase("y");

        Menu(nama, isMember);
        System.out.print("\nBerapa jenis menu yang ingin dipesan? ");
        int jumlahJenis = sc.nextInt();
        int totalHarga = 0;

        for (int i = 1; i <= jumlahJenis; i++) {
            System.out.print("\nMasukkan nomor menu: ");
            int pilihanMenu = sc.nextInt();
            if (pilihanMenu < 1 || pilihanMenu > 6) {
                System.out.println("Menu tidak tersedia");
                i--;
                continue;
            }
            System.out.print("Masukkan jumlah item: ");
            int banyakItem = sc.nextInt();
            totalHarga += hitungTotalHarga10(pilihanMenu, banyakItem);

            sc.nextLine();

            System.out.print("\nMasukkan kode promo: ");
            String kodePromo = sc.nextLine();
            int diskon = hitungDiskon(totalHarga, kodePromo, isMember);
            int totalBayar = totalHarga - diskon;

            System.out.println("\n===== RINCIAN PEMBAYARAN =====");
            System.out.println("Total harga  : Rp" + totalHarga);
            System.out.println("Total diskon : Rp" + diskon);
            System.out.println("Total bayar  : Rp" + totalBayar);
        }
    }
}