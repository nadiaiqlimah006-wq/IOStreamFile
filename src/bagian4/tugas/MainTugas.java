// Nama : Nadia Iqlimah
// NPM  : 2410010215

package tugas;

public class MainTugas {
    public static void main(String[] args) {

        // Array kategori (ukuran tetap)
        String[] kategori = {"Elektronik", "Makanan & Minuman", "Alat Tulis", "Pakaian", "Peralatan Rumah"};
        System.out.println("=== Kategori Barang Toko ===");
        for (int i = 0; i < kategori.length; i++) {
            System.out.println((i + 1) + ". " + kategori[i]);
        }
        System.out.println();

        // Tambah minimal 5 barang
        Gudang gudang = new Gudang("barang.txt");
        gudang.tambahBarang(new Barang("Laptop ASUS VivoBook", 8500000, 10));
        gudang.tambahBarang(new Barang("Mouse Wireless", 250000, 50));
        gudang.tambahBarang(new Barang("Buku Tulis Sidu", 5000, 200));
        gudang.tambahBarang(new Barang("Pensil 2B", 3500, 150));
        gudang.tambahBarang(new Barang("Kaos Polos", 75000, 80));

        System.out.println("=== Data Barang Awal ===");
        gudang.tampilkanSemua();
        System.out.printf("Total Nilai Persediaan: Rp%,.0f%n", gudang.totalNilai());
        System.out.println();

        // Simpan ke berkas
        gudang.simpanKeBerkas();
        System.out.println();

        // Muat ulang dari berkas (bukti data tersimpan)
        System.out.println("=== Memuat ulang dari berkas ===");
        Gudang gudangBaru = new Gudang("barang.txt");
        gudangBaru.muatDariBerkas();
        System.out.println();
        gudangBaru.tampilkanSemua();
        System.out.println();
        System.out.printf("Total Nilai Persediaan: Rp%,.0f%n", gudangBaru.totalNilai());
        System.out.println("Jumlah jenis barang: " + gudangBaru.jumlahBarang());
    }
}