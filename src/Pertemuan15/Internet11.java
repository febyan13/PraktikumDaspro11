package Pertemuan15;

import java.util.Scanner;

public class Internet11 {
    public static double hitungRataRata(double[] hasilUji, int jumlahGagal) {

        double total = 0;
        int jumlahBerhasil = hasilUji.length - jumlahGagal;

        for (double nilai : hasilUji) {
            total += nilai;
        }

        if (jumlahBerhasil == 0) {
            return 0;
        }
        return total / jumlahBerhasil;
    }

    public static void status(double hitungRataRata) {
        String status;
        if (hitungRataRata >= 20) {
            status = "LAYAK";
        } else {
            status = "TIDAK LAYAK";
        }
        System.out.println("Status\t\t\t: "+status);
    }

    public static void main(String[] args) {

        Scanner feby = new Scanner(System.in);

        double hasilUji[] = new double[5];
        int jumlahGagal = 0;

        for (int i = 0; i < 5; i++) {
            System.out.print("Uji ke-" + (i + 1) + " (Mbps): ");
            hasilUji[i] = feby.nextDouble();
            if (hasilUji[i] == 0) {
                jumlahGagal++;
            }
        }
        System.out.println();
        System.out.println("Jumlah uji gagal\t: "+jumlahGagal);
        double rataRataBerhasil = hitungRataRata(hasilUji, jumlahGagal);
        System.out.println("rata-rata uji berhasil\t: "+rataRataBerhasil);
        status(rataRataBerhasil);
    }

}
