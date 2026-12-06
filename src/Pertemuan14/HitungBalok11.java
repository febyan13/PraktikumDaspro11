package Pertemuan14;

import java.util.Scanner;

public class HitungBalok11 {

    static int hitungLuas(int pjg, int lb) {
        int Luas = pjg * lb;
        return Luas;
    }

    static int hitungVolume(int tinggi, int a, int b) {
        int volume = hitungLuas(a, b) * tinggi;
        return volume;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int p, l, t;

        System.out.println("Masukkan panjang");
        p = input.nextInt();

        System.out.println("Masukkan lebar");
        l = input.nextInt();

        System.out.println("Masukkan tinggi");
        t = input.nextInt();

        // Versi TANPA fungsi
        int L = p * l;
        int vol = p * l * t;
        System.out.println("\n=== Tanpa Fungsi ===");
        System.out.println("Luas persegi panjang adalah " + L);
        System.out.println("Volume balok adalah " + vol);

        // Versi DENGAN fungsi
        int luasFungsi = hitungLuas(p, l);
        int volFungsi = hitungVolume(t, p, l);
        System.out.println("\n=== Dengan Fungsi ===");
        System.out.println("Luas Persegi Panjang adalah " + luasFungsi);
        System.out.println("Volume Balok adalah " + volFungsi);

        input.close();
    }
}