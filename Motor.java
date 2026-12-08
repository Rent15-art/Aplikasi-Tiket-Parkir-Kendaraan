package aplikasi.tiket.parkir.kendaraan;

/**
 *
 * @author Reni Yuniarti Putri
 */
public class Motor extends Kendaraan {
    private int cc;

    public Motor(String plat, String merk, int jamMasuk, int cc) {
        super(plat, merk, jamMasuk);
        this.cc = cc;
    }

    @Override
    public void tampilkanInfo() {
        System.out.println("[MOTOR]");
        super.tampilkanInfo();
        System.out.println("Mesin     : " + cc + " cc");
    }
}
