package Pertemuan14;

import java.util.Scanner;

public class TabungKerucut11 {

    static double luasLingkaran(double r) {
        double l = 3.14 * r * r;
        return l;
    }

    static double volumeTabung(double r, double t) {
        double v = luasLingkaran(r) * t;
        return v;
    }

    static double luasPermukaanTabung(double r, double t) {
        double lPermukaan = luasLingkaran(r) + 2 * 3.14 * r * t;
        return lPermukaan;
    }

    static double volumeKerucut(double r, double t) {
        double vKerucut = volumeTabung(r, t) / 3;
        return vKerucut;
    }

    public static void main(String[] args) {
        Scanner feby = new Scanner(System.in);
        int pilihan;

        do {
            System.out.println("\n===== MENU PERHITUNGAN =====");
            System.out.println("1. Luas lingkaran");
            System.out.println("2. Volume tabung");
            System.out.println("3. Luas permukaan tabung");
            System.out.println("4. Volume kerucut");
            System.out.println("0. Keluar");
            System.out.print("Pilih: ");
            pilihan = feby.nextInt();

            double r, t;
            switch (pilihan) {
                case 1:
                    System.out.print("Jari-jari (r): ");
                    r = feby.nextDouble();
                    System.out.printf("Luas lingkaran = %.2f%n", luasLingkaran(r));
                    break;
                case 2:
                    System.out.print("Jari-jari (r): ");
                    r = feby.nextDouble();
                    System.out.print("Tinggi (t)   : ");
                    t = feby.nextDouble();
                    System.out.printf("Volume tabung = %.2f%n", volumeTabung(r, t));
                    break;
                case 3:
                    System.out.print("Jari-jari (r): ");
                    r = feby.nextDouble();
                    System.out.print("Tinggi (t)   : ");
                    t = feby.nextDouble();
                    System.out.printf("Luas permukaan tabung = %.2f%n", luasPermukaanTabung(r, t));
                    break;
                case 4:
                    System.out.print("Jari-jari (r): ");
                    r = feby.nextDouble();
                    System.out.print("Tinggi (t)   : ");
                    t = feby.nextDouble();
                    System.out.printf("Volume kerucut = %.2f%n", volumeKerucut(r, t));
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Pilihan tidak valid.");
            }
        } while (pilihan != 0);
    }
}
