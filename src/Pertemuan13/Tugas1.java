package Pertemuan13;

import java.util.Scanner;

public class Tugas1 {
    public static void main(String[] args) {
        
        Scanner feby = new Scanner(System.in);
        
        int jawaban;
        double totKeseluruhan=0;
        int survei[][] = new int [10][6];

        double totRataPer=0;
        for (int i = 0; i < survei.length; i++) {
            System.out.println("Responden ke-"+(i+1));
            double totalNilai=0;
            double rataPert=0;
            for (int j = 0; j < survei[0].length; j++) {
                System.out.print("Jawaban pertanyaan " + (j + 1) + " (1-5): ");
                jawaban = feby.nextInt();
                
                if (jawaban>0 && jawaban<6) {
                    survei[i][j]=jawaban;
                    totalNilai+=jawaban;
                } else {
                    System.out.println("Jawaban harus 1 sampai 5!");
                    j--;
                }
                
                
            }
            totKeseluruhan+=totalNilai;
            rataPert = totalNilai/survei[0].length;
            totRataPer+=rataPert;
            System.out.println("Rata-rata pertanyaan: "+rataPert);
        }
        System.out.println();
        double rataResponder = totRataPer/survei.length;
        System.out.println("Rata-rata Responder: "+rataResponder);
        double rataKeseluruhan = totKeseluruhan/(survei.length*survei[0].length);
        System.out.println("Rata-rata keseluruhan: "+rataKeseluruhan);
    }
}
