package aplikasi.tiket.parkir.kendaraan;

/**
 *
 * @author Reni Yuniarti Putri
 */
public class Main {
    static void ubahAngka(int x) {
        x = x + 100;
        System.out.println("  di dalam method, x = " + x);
    }

    static void ubahMerk(Kendaraan k) {
        k.setMerk("Merk diubah");
    }
    
    public static void main(String[] args) {
        System.out.println("===== TIKET PARKIR KENDARAAN =====\n");
        
        Motor motor = new Motor("T 1234 AB", "Honda Vario", 8, 110);
        Mobil mobil = new Mobil("T 6789 DE", "Toyota Avanza", 9, 7);
        Kendaraan umum = new Kendaraan();
        
        motor.tampilkanInfo();
        System.out.println();
        mobil.tampilkanInfo();
        System.out.println();
        
        // atribut privat, aksesnya lewat getter setter
        System.out.println("Plat motor: " + motor.getPlat());
        motor.setJamMasuk(30);
        System.out.println("Jam masuk motor: " + motor.getJamMasuk());
        motor.setJamMasuk(8);
        System.out.println();
        
        // static
        System.out.println("Jumlah kendaraan: " + Kendaraan.getJumlah());
        System.out.println("Tarif per jam: Rp" + Kendaraan.TARIF);
        System.out.println();
        
        // passing parameter
        System.out.println("--- pasing parameter ---");
        int angka = 10;
        ubahAngka(angka);
        System.out.println(" di luar method, angka = " +angka);
        ubahMerk(umum);
        System.out.println(" Merk umum jadi: " + umum.getMerk());
        System.out.println();
        
        Petugas petugas = new Petugas("Pak Delin");
        petugas.prosesKeluar(motor, 11);
        petugas.prosesKeluar(motor, 12);   // harusnya gagal
        petugas.prosesKeluar(mobil, 14);
        System.out.println("\nTotal pendapatan " + petugas.getNama() + ": Rp" + petugas.getPendapatan());

        // object sudah tidak dipakai lagi
        umum = null;
        System.gc();
        System.out.println("\nobject umum sudah null, nanti dibersihkan garbage collector");   
    }
    
}
