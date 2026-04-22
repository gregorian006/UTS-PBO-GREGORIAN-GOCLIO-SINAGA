package jawaban2;

/**
 * Kelas Kendaraan merepresentasikan kendaraan yang parkir.
 * Menggunakan method overloading untuk menghitung biaya parkir
 * berdasarkan input manual (durasi jam) atau jam masuk & jam keluar.
 */
public class Kendaraan {
    private String jenisKendaraan;
    private int durasiParkir;

    // Constructor menerima parameter jenis kendaraan
    public Kendaraan(String jenisKendaraan) {
        this.jenisKendaraan = jenisKendaraan;
        this.durasiParkir = 0;
    }

    // Getter
    public String getJenisKendaraan() {
        return jenisKendaraan;
    }

    public int getDurasiParkir() {
        return durasiParkir;
    }

    /**
     * Mengembalikan tarif parkir per jam sesuai jenis kendaraan.
     * Motor: Rp2000, Mobil: Rp5000, Truk: Rp10000.
     */
    private double getBiayaPerJam() {
        switch (jenisKendaraan.toLowerCase()) {
            case "motor":
                return 2000;
            case "mobil":
                return 5000;
            case "truk":
                return 10000;
            default:
                return 0;
        }
    }

    /**
     * Overloading method 1: Menghitung biaya parkir berdasarkan durasi manual.
     * Parameter: durasi parkir dalam jam (int).
     */
    public double hitungBiaya(int durasi) {
        this.durasiParkir = durasi;
        double biaya = durasi * getBiayaPerJam();
        // Diskon 10% jika durasi lebih dari 5 jam
        if (durasi > 5) {
            biaya *= 0.9;
        }
        return biaya;
    }

    /**
     * Overloading method 2: Menghitung biaya parkir berdasarkan jam masuk dan jam keluar.
     * Parameter: jam masuk (int) dan jam keluar (int).
     */
    public double hitungBiaya(int jamMasuk, int jamKeluar) {
        int durasi = jamKeluar - jamMasuk;
        return hitungBiaya(durasi);
    }

    /**
     * Menampilkan ringkasan parkir: jenis kendaraan, durasi, dan total biaya.
     */
    public void tampilkanRingkasan(double totalBiaya) {
        System.out.println("\n---- PARKING SUMMARY ----");
        System.out.println("Vehicle Type   : " + jenisKendaraan);
        System.out.println("Parking Time   : " + durasiParkir + " hour(s)");
        System.out.println("Total Fee      : Rp" + totalBiaya);
    }
}
