package Pertemuan14;

public class RekapLaundry11 {

    static int[][] inputBerat(int[][] berat) {
        return berat;
    }

    static void tampilData(int[][] berat, String[] Hari, String[] layanan, int[] harga) {
        System.out.printf("%-16s %-10s", "Layanan", "Harga/kg");
        for (int i = 0; i < Hari.length; i++) {
            System.out.printf("%-10s", Hari[i]);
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
        int[][] Berat = { { 12, 15, 10, 18, 20, 25 }, { 20, 18, 22, 15, 30, 35 }, { 8, 5, 10, 7, 6, 12 },
                { 3, 6, 2, 5, 8, 10 } };
        String[] layanan = { "Cuci Kering", "Cuci Setrika", "Setrika Saja", "Express" };
        int[] harga = { 6000, 8000, 5000, 12000 };
        String[] hari = { "Senin", "Selasa", "Rabu", "Kamis", "Jumat", "Sabtu" };

        inputBerat(Berat);
        tampilData(Berat, hari, layanan, harga);
        System.out.println("\n======= Total Berat Perlayanan ======");
        for (int i = 0; i < layanan.length; i++) {
            System.out.println("Total berat layanan " + layanan[i] + ": " + totalPerLayanan(Berat, i) + " kg");
        }
        tampilLayananTertinggi(layanan, Berat);
        int idx = HariTersibuk(Berat);
        System.out.println("Hari tersibuk: " + hari[idx]);
        System.out.println("\n====== PENDAPATAN ======");
        hitungPendapatan(harga, layanan, Berat);
    }
}
