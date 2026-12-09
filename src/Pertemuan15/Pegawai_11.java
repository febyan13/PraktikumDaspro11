package Pertemuan15;

import java.util.Scanner;

public class Pegawai_11 {
    public static int cariJamTerbanyak(int jam[]) {
        int total = 0;
        int max = jam[0];
        for (int i = 0; i < jam.length; i++) {
            if (max < jam[i]) {
                max = jam[i];
            }
        }
        return max;
    }

    public static String tentukanStatusLembur(int tot) {

        String status;

        if (tot > 40) {
            status = "LEMBUR";
        } else {
            status = "TIDAK LEMBUR";
        }
        return status;
    }

    public static void main(String[] args) {

        Scanner feby = new Scanner(System.in);

        int jumlahPegawai;
        String nama;
        System.out.print("Masukkan jumlah pegawai: ");
        jumlahPegawai = feby.nextInt();
        feby.nextLine();
        System.out.println();

        int total;
        int jam[][] = new int[jumlahPegawai][5];
        for (int i = 0; i < jam.length; i++) {
            total = 0;
            System.out.print("Nama pegawai: ");
            nama = feby.nextLine();
            for (int j = 0; j < jam[0].length; j++) {
                System.out.print("Masukkan jam kerja hari ke-" + (j + 1) + ": ");
                jam[i][j] = feby.nextInt();
                feby.nextLine();
                if (jam[i][j] < 0 || jam[i][j] > 12) {
                    System.out.println("Jam tidak valid, ulangi!");
                    j--;
                    continue;
                }
                total += jam[i][j];
            }
            System.out.println("Jam kerja terbanyak pada pegawai " + nama + ": " + cariJamTerbanyak(jam[i]));
            System.out.println("Status: "+tentukanStatusLembur(total));
            System.out.println();

        }

        int max=-1;
        int totPerhari;
        int idx=0;
        for (int i = 0; i < jam[0].length; i++) {
            totPerhari=0;
            for (int j = 0; j < jam.length; j++) {
                totPerhari+=jam[j][i];
                if (max<totPerhari) {
                    max=totPerhari;
                    idx=j;
                }
            }
            System.out.println("Total jam kerja pada hari ke-"+(i+1)+": "+totPerhari);
        }
        System.out.println("Hari dengan total jam kerja tertinggi adalah hari ke-"+ (idx+1));
    }
}
