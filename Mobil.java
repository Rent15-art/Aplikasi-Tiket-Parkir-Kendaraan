package aplikasi.tiket.parkir.kendaraan;

/**
 *
 * @author Reni Yuniarti Putri
 */
public class Mobil extends Kendaraan {
    private int jumlahPenumpang;

    public Mobil(String plat, String merk, int jamMasuk, int jumlahPenumpang) {
        super(plat, merk, jamMasuk);
        this.jumlahPenumpang = jumlahPenumpang;
    }

    @Override
    public void tampilkanInfo() {
        System.out.println("[MOBIL]");
        super.tampilkanInfo();
        System.out.println("Kapasitas : " + jumlahPenumpang + " penumpang");
    }

    // tarif mobil 2x lipat dari motor
    @Override
    public int hitungTarif(int durasi) {
        return super.hitungTarif(durasi) * 2;
    } 
}
