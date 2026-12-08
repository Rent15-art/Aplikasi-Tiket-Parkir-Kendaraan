package aplikasi.tiket.parkir.kendaraan;

/**
 *
 * @author Reni Yuniarti Putri
 */
public class Petugas {
    private String nama;
    private int pendapatan;

    public Petugas(String nama) {
        this.nama = nama;
        this.pendapatan = 0;
    }

    public String getNama() {
        return nama;
    }

    public int getPendapatan() {
        return pendapatan;
    }

    public void prosesKeluar(Kendaraan k, int jamKeluar) {
        if (!k.tandaiKeluar()) {
            System.out.println("Tiket #" + k.getNoTiket() + " sudah pernah dipakai keluar!");
            return;
        }
        int durasi = k.hitungDurasi(jamKeluar);
        int tarif = k.hitungTarif(durasi);
        pendapatan += tarif;
        System.out.println(nama + " proses tiket #" + k.getNoTiket() + " (" + k.getPlat()
                + ") | " + durasi + " jam | Rp" + tarif);
    }
}
