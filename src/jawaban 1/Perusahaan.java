package jawaban1;

import java.util.ArrayList;

/**
 * Kelas Perusahaan mengelola daftar karyawan.
 * Menyediakan metode untuk menambah, menghapus, mengubah posisi/gaji,
 * menampilkan semua karyawan, dan mencari karyawan berdasarkan ID.
 */
public class Perusahaan {
    private ArrayList<Karyawan> daftarKaryawan;

    // Constructor menginisialisasi daftar karyawan kosong
    public Perusahaan() {
        this.daftarKaryawan = new ArrayList<>();
    }

    /**
     * Mencari karyawan berdasarkan ID.
     * Mengembalikan objek Karyawan jika ditemukan, null jika tidak.
     */
    public Karyawan cariKaryawan(String id) {
        for (Karyawan k : daftarKaryawan) {
            if (k.getId().equals(id)) {
                return k;
            }
        }
        return null;
    }

    /**
     * Menambahkan karyawan baru ke daftar.
     * Melakukan validasi: ID tidak boleh duplikat dan gaji tidak boleh negatif.
     */
    public boolean tambahKaryawan(String id, String nama, String posisi, double gaji) {
        // Validasi ID duplikat
        if (cariKaryawan(id) != null) {
            System.out.println("Gagal! Karyawan dengan ID " + id + " sudah ada.");
            return false;
        }
        // Validasi gaji tidak negatif
        if (gaji < 0) {
            System.out.println("Gagal! Gaji tidak boleh negatif.");
            return false;
        }
        daftarKaryawan.add(new Karyawan(id, nama, posisi, gaji));
        System.out.println("Karyawan berhasil ditambahkan.");
        return true;
    }

    /**
     * Menghapus karyawan berdasarkan ID.
     * Melakukan validasi apakah ID tersebut ada di daftar.
     */
    public boolean hapusKaryawan(String id) {
        Karyawan k = cariKaryawan(id);
        if (k == null) {
            System.out.println("Karyawan dengan ID tersebut tidak ditemukan.");
            return false;
        }
        daftarKaryawan.remove(k);
        System.out.println("Karyawan berhasil dihapus.");
        return true;
    }

    /**
     * Mengubah posisi karyawan berdasarkan ID.
     * Melakukan validasi apakah ID tersebut ada di daftar.
     */
    public boolean ubahPosisi(String id, String posisiBaru) {
        Karyawan k = cariKaryawan(id);
        if (k == null) {
            System.out.println("Karyawan dengan ID tersebut tidak ditemukan.");
            return false;
        }
        k.setPosisi(posisiBaru);
        System.out.println("Posisi berhasil diubah.");
        return true;
    }

    /**
     * Mengubah gaji karyawan berdasarkan ID.
     * Melakukan validasi: ID harus ada dan gaji baru tidak boleh negatif.
     */
    public boolean ubahGaji(String id, double gajiBaru) {
        Karyawan k = cariKaryawan(id);
        if (k == null) {
            System.out.println("Karyawan dengan ID tersebut tidak ditemukan.");
            return false;
        }
        if (gajiBaru < 0) {
            System.out.println("Gagal! Gaji tidak boleh negatif.");
            return false;
        }
        k.setGaji(gajiBaru);
        System.out.println("Gaji berhasil diubah.");
        return true;
    }

    /**
     * Menampilkan seluruh data karyawan yang terdaftar.
     */
    public void tampilkanSemuaKaryawan() {
        if (daftarKaryawan.isEmpty()) {
            System.out.println("Belum ada karyawan yang terdaftar.");
            return;
        }
        System.out.println("\n=== DAFTAR KARYAWAN ===");
        for (Karyawan k : daftarKaryawan) {
            System.out.println(k);
        }
    }

    /**
     * Menghitung dan menampilkan total gaji seluruh karyawan (fitur tambahan).
     */
    public void laporanTotalGaji() {
        double total = 0;
        for (Karyawan k : daftarKaryawan) {
            total += k.getGaji();
        }
        System.out.println("Total gaji seluruh karyawan: Rp" + total);
    }
}
