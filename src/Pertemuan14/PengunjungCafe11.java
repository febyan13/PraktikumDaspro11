package Pertemuan14;

public class PengunjungCafe11 {
    static void daftarPengunjung(int nomorMeja, String... namaPengunjung) {
        System.out.println("Meja nomor " + nomorMeja);
        System.out.println("Daftar Nama Pengunjung:");
        for (String nama : namaPengunjung) {
            System.out.println("- " + nama);
        }

    }

    static int hitungTotalBelanja(int... harga) {
        int totalBelanja = 0;

        for (int i = 0; i < harga.length; i++) {
            totalBelanja += harga[i];
        }

        System.out.println("Total belanja anda: " + totalBelanja);

        return totalBelanja;
    }

    public static void main(String[] args) {
        int nomor = 1;
        String menu[] = { "Ali", "Budi", "Citra" };
        daftarPengunjung(nomor, menu);

        int harga[] = { 1, 3, 5 };
        hitungTotalBelanja(harga);
    }
}
