package Pertemuan15;

import java.util.Scanner;

public class NilaiMhs11 {
    public static double hitungNA(double kuis, double uas, double uts, double rataTugas) {
        double na = 0;

        na = 0.35 * kuis + 0.15 * uts + 0.3 * uas + 0.2 * rataTugas;

        return na;
    }

    static String tentukanStatus(double na) {
        String status;

        if (na > 50) {
            status = "LULUS";
        } else {
            status = "TIDAK LULUS";
        }
        return status;
    }

    public static void main(String[] args) {

        Scanner feby = new Scanner(System.in);

        double kuis, uas, uts;
        double[] tugas = new double[5];
        double totalTugas = 0, rataTugas, na;
        int i, jumlahMhs, jumlahLulus, jumlahTidakLulus;
        char tambah;
        String nama, status;

        jumlahMhs = 0;
        jumlahLulus = 0;
        jumlahTidakLulus = 0;

        do {
            System.out.println("\n====== INPUT NAMA ======");
            System.out.print("Masukkan nama: ");
            nama = feby.nextLine();
            jumlahMhs++;

            na = 0;
            totalTugas = 0;
            kuis = 0;
            uts = 0;
            uas = 0;

            do {
                System.out.println("\n====== KUIS ======");
                System.out.print("Masukkan nilai kuis: ");
                kuis = feby.nextDouble();
                feby.nextLine();
                if (kuis < 0 || kuis > 100) {
                    System.out.println("Nilai tidak valid");
                }

            } while (kuis < 0 || kuis > 100);
            do {
                System.out.println("\n====== UAS ======");
                System.out.print("Masukkan nilai uas: ");
                uas = feby.nextDouble();
                feby.nextLine();
                if (uas < 0 || uas > 100) {
                    System.out.println("Nilai tidak valid");
                }

            } while (uas < 0 || kuis > uas);
            do {
                System.out.println("\n====== UTS ======");
                System.out.print("Masukkan nilai uts: ");
                uts = feby.nextDouble();
                feby.nextLine();
                if (uts < 0 || uts > 100) {
                    System.out.println("Nilai tidak valid");
                }

            } while (uas < 0 || kuis > uas);
            System.out.println("\n====== TUGAS ======");
            for (int j = 0; j < tugas.length; j++) {
                do {
                    System.out.print("Masukkan nilai tugas ke-" + (j + 1) + ": ");
                    tugas[j] = feby.nextDouble();
                    feby.nextLine();
                    if (tugas[j] < 0 || tugas[j] > 100) {
                        System.out.println("Nilai tidak valid");
                    }
                } while (tugas[j] < 0 || tugas[j] > 100);
                totalTugas += tugas[j];
            }
            System.out.println("\n====== HASIL ======");
            rataTugas = totalTugas / tugas.length;
            System.out.println("Rata-rata tugas: " + rataTugas);
            na = hitungNA(kuis, uas, uts, rataTugas);
            System.out.println("Nilai akhir adalah " + na);
            status = tentukanStatus(na);
            System.out.println("Status: " + status);
            System.out.print("Mau taambah (y/n): ");
            tambah = feby.next().charAt(0);
            if (na > 50) {
                jumlahLulus++;
            } else {
                jumlahTidakLulus++;
            }
            feby.nextLine();
        } while (tambah == 'y' || tambah == 'Y');

        System.out.println("\n====== RECAP ======");
        System.out.println("Jumlah Mahasiswa: " + jumlahMhs);
        System.out.println("Jumlah lulus: " + jumlahLulus);
        System.out.println("Jumlah tidak lulus: " + jumlahTidakLulus);
    }
}
