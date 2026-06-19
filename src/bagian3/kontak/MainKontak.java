package bagian3.kontak;

public class MainKontak {
    public static void main(String[] args) {

        System.out.println("=== Membuat dan menyimpan buku kontak ===");
        BukuKontak buku = new BukuKontak("kontak.txt");
        buku.tambahKontak(new Kontak("Andi", "0811111", "andi@email.com"));
        buku.tambahKontak(new Kontak("Budi", "0822222", "budi@email.com"));
        buku.tambahKontak(new Kontak("Citra", "0833333", "citra@email.com"));
        buku.tambahKontak(new Kontak("Dewi", "0844444", "dewi@email.com"));
        buku.tampilkanSemua();
        buku.simpanKeBerkas();

        System.out.println();
        System.out.println("=== Memuat ulang dari berkas ===");
        BukuKontak bukuLain = new BukuKontak("kontak.txt");
        bukuLain.muatDariBerkas();
        bukuLain.tampilkanSemua();
        System.out.println("Jumlah kontak: " + bukuLain.jumlahKontak());

        System.out.println();
        System.out.println("=== Soal 1: Cari kontak ===");
        bukuLain.cariKontak("Budi");
        bukuLain.cariKontak("Fajar");

        System.out.println();
        System.out.println("=== Soal 3: Hapus kontak ===");
        bukuLain.hapusKontak("Citra");
        System.out.println();
        bukuLain.tampilkanSemua();
    }
}