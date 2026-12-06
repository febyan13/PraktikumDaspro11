package Pertemuan14;

public class PengunjungCafe11 {
    static void daftarPengunjung(int nomorMeja,String... namaPengunjung){
        System.out.println("Meja nomor " + nomorMeja);
        System.out.println("Daftar Nama Pengunjung:");
        for (String nama : namaPengunjung) {
            System.out.println("- " + nama);   
        }

    }

    public static void main(String[] args) {
        int nomor=1;
        String menu[]={"Ali", "Budi", "Citra"};
        daftarPengunjung(nomor, menu);
    }
}
