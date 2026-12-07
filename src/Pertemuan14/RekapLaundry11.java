package Pertemuan14;

import java.util.Scanner;

public class RekapLaundry11 {

    static int[][] inputBerat(int[][] berat) {
        return berat;
    }

    static void tampilData(int[][] berat, String[] layanan, int[] harga) {
        System.out.printf("%-16s %-10s", "Layanan", "Harga/kg");
        for (int i = 0; i < berat[0].length; i++) {
            System.out.printf("%-10s", "Hari ke-" + (i + 1));
        }
        System.out.println();
        for (int i = 0; i < berat.length; i++) {
            System.out.printf("%-16s %-10s", layanan[i], harga[i]);
            for (int j = 0; j < berat[0].length; j++) {
                System.out.printf("%-10d", berat[i][j]);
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

    static void tampilLayananTertinggi(String[] layanan, int[][] data) {
        int idxmax = 0;
        for (int i = 0; i < data.length; i++) {
            if (totalPerLayanan(data, i) > totalPerLayanan(data, idxmax)) {
                idxmax = i;
            }
        }
        System.out.println("\nLayanan dengan total cucian tertinggi: " + layanan[idxmax] + ", dan total beratnya: "
                + totalPerLayanan(data, idxmax) + " kg");
    }

    static int HariTersibuk(int[][] data) {
        int idxHari = 0;
        int max = -1;
        for (int i = 0; i < data[0].length; i++) {
            int totalHari = 0;
            for (int j = 0; j < data.length; j++) {
                totalHari += data[j][i];
                if (max < totalHari) {
                    max = totalHari;
                    idxHari = i;
                }
            }
        }
        return idxHari;
    }

    static void hitungPendapatan(int harga[], String layanan[], int[][] data) {
        int totalPendapatan = 0;
        for (int i = 0; i < layanan.length; i++) {
            int pendapatan = totalPerLayanan(data, i) * harga[i];
            totalPendapatan += pendapatan;
            System.out.println("Pendapatan " + layanan[i] + " : Rp." + pendapatan);
        }
        System.out.println("Total pendapatan : Rp." + totalPendapatan);
    }

    public static void main(String[] args) {

        Scanner feby = new Scanner(System.in);

        System.out.print("Jumlah layanan: ");
        int jmlLayanan = feby.nextInt();
        System.out.print("Jumlah Hari: ");
        int jmlHari = feby.nextInt();
        feby.nextLine();

        int[][] Berat = new int[jmlLayanan][jmlHari];
        String[] layanan = new String[jmlLayanan];

        System.out.println("\n====== Masukkan Nama Layanan ======");
        for (int i = 0; i < jmlLayanan; i++) {
            System.out.print("Nama layanan ke-" + (i + 1) + ": ");
            layanan[i] = feby.nextLine();
        }

        int[] harga = new int[jmlLayanan];
        System.out.println("\n====== Masukkan Harga Perlayanan ======");
        for (int i = 0; i < jmlLayanan; i++) {
            System.out.print("Harga layanan " + layanan[i] + ": Rp.");
            harga[i] = feby.nextInt();
        }

        for (int i = 0; i < Berat.length; i++) {
            System.out.println("\n====== Masukkan Berat Layanan " + layanan[i] + " ======");
            for (int j = 0; j < Berat[0].length; j++) {
                System.out.print("Hari ke-" + (j + 1) + " (kg): ");
                Berat[i][j] = feby.nextInt();
            }
        }
        inputBerat(Berat);
        tampilData(Berat, layanan, harga);
        System.out.println("\n======= Total Berat Perlayanan ======");
        for (int i = 0; i < layanan.length; i++) {
            System.out.println("Total berat layanan " + layanan[i] + ": " + totalPerLayanan(Berat, i) + " kg");
        }
        tampilLayananTertinggi(layanan, Berat);
        int idx = HariTersibuk(Berat);
        System.out.println("Hari tersibuk adalah hari ke-" + (idx+1));
        System.out.println("\n====== PENDAPATAN ======");
        hitungPendapatan(harga, layanan, Berat);
    }
}
