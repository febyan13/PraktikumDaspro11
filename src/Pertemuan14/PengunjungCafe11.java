package Pertemuan14;

public class PengunjungCafe11 {
    static void daftarPengunjung(String... namaPengunjung){
        System.out.println("Daftar Nama Pengunjung:");
        for (String nama : namaPengunjung) {
            System.out.println("- " + nama);   
        }

    }

    public static void main(String[] args) {
        String menu[]={"Ali", "Budi", "Citra"};
        daftarPengunjung(menu);
    }
}
