package jawaban1;

import java.util.Scanner;

/**
 * Kelas utama untuk menjalankan Sistem Manajemen Data Karyawan.
 * Menyediakan menu interaktif untuk mengelola data karyawan.
 */
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Perusahaan perusahaan = new Perusahaan();
        int pilihan;

        // Loop utama menu program
        do {
            System.out.println("\n=== SISTEM MANAJEMEN KARYAWAN ===");
            System.out.println("1. Tambah Karyawan");
            System.out.println("2. Hapus Karyawan");
            System.out.println("3. Ubah Posisi");
            System.out.println("4. Ubah Gaji");
            System.out.println("5. Tampilkan Semua Karyawan");
            System.out.println("6. Cari Karyawan berdasarkan ID");
            System.out.println("7. Laporan Total Gaji");
            System.out.println("8. Keluar");
            System.out.print("Masukkan pilihan: ");
            pilihan = scanner.nextInt();
            scanner.nextLine(); // membersihkan newline

            switch (pilihan) {
                case 1:
                    // Tambah karyawan baru
                    System.out.print("Masukkan ID: ");
                    String id = scanner.nextLine();
                    System.out.print("Masukkan Nama: ");
                    String nama = scanner.nextLine();
                    System.out.print("Masukkan Posisi: ");
                    String posisi = scanner.nextLine();
                    System.out.print("Masukkan Gaji: ");
                    double gaji = scanner.nextDouble();
                    perusahaan.tambahKaryawan(id, nama, posisi, gaji);
                    break;

                case 2:
                    // Hapus karyawan berdasarkan ID
                    System.out.print("Masukkan ID karyawan yang akan dihapus: ");
                    String idHapus = scanner.nextLine();
                    perusahaan.hapusKaryawan(idHapus);
                    break;

                case 3:
                    // Ubah posisi karyawan
                    System.out.print("Masukkan ID karyawan: ");
                    String idPosisi = scanner.nextLine();
                    System.out.print("Masukkan posisi baru: ");
                    String posisiBaru = scanner.nextLine();
                    perusahaan.ubahPosisi(idPosisi, posisiBaru);
                    break;

                case 4:
                    // Ubah gaji karyawan
                    System.out.print("Masukkan ID karyawan: ");
                    String idGaji = scanner.nextLine();
                    System.out.print("Masukkan gaji baru: ");
                    double gajiBaru = scanner.nextDouble();
                    perusahaan.ubahGaji(idGaji, gajiBaru);
                    break;

                case 5:
                    // Tampilkan semua karyawan
                    perusahaan.tampilkanSemuaKaryawan();
                    break;

                case 6:
                    // Cari karyawan berdasarkan ID (fitur tambahan)
                    System.out.print("Masukkan ID karyawan: ");
                    String idCari = scanner.nextLine();
                    Karyawan hasil = perusahaan.cariKaryawan(idCari);
                    if (hasil != null) {
                        System.out.println("Karyawan ditemukan: " + hasil);
                    } else {
                        System.out.println("Karyawan dengan ID tersebut tidak ditemukan.");
                    }
                    break;

                case 7:
                    // Laporan total gaji (fitur tambahan)
                    perusahaan.laporanTotalGaji();
                    break;

                case 8:
                    System.out.println("Terima kasih. Program selesai.");
                    break;

                default:
                    System.out.println("Pilihan tidak valid. Silakan coba lagi.");
            }
        } while (pilihan != 8);

        scanner.close();
    }
}
