package aplikasi.tiket.parkir.kendaraan;

/**
 *
 * @author Reni Yuniarti Putri
 */
public class Kendaraan {
    // static: punya class, bukan punya object
    private static int jumlah = 0;
    public static final int TARIF = 3000;

    private int noTiket;
    private String plat;
    protected String merk;
    private int jamMasuk;
    private boolean sudahKeluar;

    // constructor tanpa parameter
    public Kendaraan() {
        this("TANPA-PLAT", "Tidak diketahui", 0);
    }

    public Kendaraan(String plat, String merk, int jamMasuk) {
        this.plat = plat;
        this.merk = merk;
        setJamMasuk(jamMasuk);
        this.sudahKeluar = false;
        jumlah++;
        this.noTiket = jumlah;
    }

    public int getNoTiket() {
        return noTiket;
    }

    public String getPlat() {
        return plat;
    }

    public String getMerk() {
        return merk;
    }

    public void setMerk(String merk) {
        this.merk = merk;
    }

    public int getJamMasuk() {
        return jamMasuk;
    }

    public void setJamMasuk(int jamMasuk) {
        if (jamMasuk >= 0 && jamMasuk <= 23) {
            this.jamMasuk = jamMasuk;
        } else {
            System.out.println("Jam masuk tidak valid, diisi 0");
            this.jamMasuk = 0;
        }
    }

    // return false kalau tiket sudah pernah dipakai keluar
    public boolean tandaiKeluar() {
        if (sudahKeluar) {
            return false;
        }
        sudahKeluar = true;
        return true;
    }

    public int hitungDurasi(int jamKeluar) {
        int durasi = jamKeluar - jamMasuk;
        if (durasi < 1) {
            durasi = 1;   // minimal 1 jam
        }
        return durasi;
    }

    public int hitungTarif(int durasi) {
        return durasi * TARIF;
    }

    public void tampilkanInfo() {
        System.out.println("No Tiket  : " + noTiket);
        System.out.println("Plat      : " + plat);
        System.out.println("Merk      : " + merk);
        System.out.println("Jam masuk : " + jamMasuk + ":00");
        if (sudahKeluar) {
            System.out.println("Status    : Sudah keluar");
        } else {
            System.out.println("Status    : Masih parkir");
        }
    }

    public static int getJumlah() {
        return jumlah;
    }
}
