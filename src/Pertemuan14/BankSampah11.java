package Pertemuan14;

import java.util.Scanner;

public class BankSampah11 {
    static double[] inputSetoran(int n, Scanner feby) {
        double[] setoran = new double[n];
        for (int i = 0; i < setoran.length; i++) {
            System.out.print("Berat setoran nasabah ke-" + (i + 1) + " (kg): ");
            setoran[i] = feby.nextDouble();

        }
        return setoran;
    }

    static void tampilSetoran(double[] n) {
        for (int j = 0; j < n.length; j++) {
            System.out.println("berat setoran nasabah ke-" + (j + 1) + ": " + n[j] + " kg");
        }
    }

    static double totalSetoran(double[] setoran) {
        double totSetoran = 0;  
        for (int j = 0; j < setoran.length; j++) {
            totSetoran += setoran[j];
        }
        return totSetoran;
    }

    static double hitungSaldo(double[] n, double hargaperkg) {
        double saldo=0;
        for (int i = 0; i < n.length; i++) {
            saldo = 0;
            saldo = hargaperkg * n[i];
            System.out.println("Saldo nasabah ke-"+(i+1)+": Rp."+ saldo);
        }
        return saldo;
    }

    static int nasabahTerbanyak(double[] n) {
        double max = n[0];
        int indek = 0;
        for (int i = 0; i < n.length; i++) {
            if (max < n[i]) {
                max = n[i];
                indek = i;
            }
        }
        return indek;
    }

    public static void main(String[] args) {

        Scanner feby = new Scanner(System.in);

        System.out.println("=== Masukkan Setoran Tiap Nasabah (kg) ===");
        System.out.print("Jumlah nasabah: ");
        int n = feby.nextInt();

        double[] setoran = inputSetoran(n, feby);
        System.out.println("\n=== Setoran Tiap Nasabah (kg) ===");
        tampilSetoran(setoran);
        double tot = totalSetoran(setoran);
        System.out.println("\n=== Saldo Tiap Nasabah (Rp3000/kg) ===");
        hitungSaldo(setoran, 3000);
        
        int nasabahTerbanyak = nasabahTerbanyak(setoran);
        System.out.println("\n====== HASIL ======");
        System.out.println("Total setoran: " + tot);
        System.out.println("Nasabah dengan setoran terbesar adalah nasabah ke-"+(nasabahTerbanyak+1));
    }
}