package Pertemuan14;

import java.util.Scanner;

public class Kafe11 {
    public static void Menu(String namaPelanggan, String isMember, int jamKunjung) {

        System.out.println("Selamat datang, " + namaPelanggan + "!");

        if (jamKunjung>=14 && jamKunjung<=16) {
            System.out.println("Happy Hour! Diskon 20% untuk semua minuman");
        }

        if (isMember.equalsIgnoreCase("y")) {
            System.out.println("Anda adalah member, dapatkan diskon 10% untuk setiap pembelian!");
        }

        System.out.println("===== MENU RESTO KAFE =====");
        System.out.println("1. Kopi Hitam - Rp 15,000");
        System.out.println("2. Cappuccino - Rp 20,000");
        System.out.println("3. Latte - Rp 22,000");
        System.out.println("4. Teh Tarik - Rp 12,000");
        System.out.println("5. Roti Bakar - Rp 10,000");
        System.out.println("6. Mie Goreng - Rp 18,000");
        System.out.println("===========================");
        System.out.println("Silakan pilih menu yang Anda inginkan.");
    }

    public static int hitungTotalHarga11(int pilihanMenu, int banyakItem) {
        int[] hargaItems = {15000, 20000, 22000, 12000, 10000, 18000};

        int hargaTotal = hargaItems[pilihanMenu - 1] * banyakItem;
        return hargaTotal;
    }

    public static void main(String[] args) {

        Scanner feby = new Scanner(System.in);
        String nama,status;
        int jam;

        System.out.print("Nama pelanggan: ");
        nama=feby.nextLine();
        System.out.print("Status member(y/n): ");
        status=feby.nextLine();
        System.out.print("Jam kunjung: ");
        jam=feby.nextInt();
        feby.nextLine();

        Menu(nama, status, jam);

        int totalBayar=0;
        while (true) {
            System.out.print("\nMasukkan nomor menu yang ingin Anda pesan (0 = selesai): ");
            int pilihanMenu = feby.nextInt();
            if (pilihanMenu==0) {
                break;
            }
            if (pilihanMenu<0||pilihanMenu>6) {
                System.out.println("Menu tidak tersedia");
                continue;
            }
            System.out.print("Masukkan jumlah item yang ingin dipesan: ");
            int banyakItem = feby.nextInt();
            
        
            totalBayar+=hitungTotalHarga11(pilihanMenu, banyakItem); 
        }

        System.out.println("Total harga untuk pesanan Anda: Rp" + totalBayar);
    }
}