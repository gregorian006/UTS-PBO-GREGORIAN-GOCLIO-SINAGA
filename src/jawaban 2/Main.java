package jawaban2;

import java.util.Scanner;

/**
 * Kelas utama untuk menjalankan Sistem Parkir ParkirChan.
 * Meminta input jenis kendaraan dan durasi parkir,
 * lalu menampilkan ringkasan parkir dan laporan akhir.
 */
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int totalKendaraan = 0;
        double totalSemuaBiaya = 0;
        String lanjut = "y";

        System.out.println("======== Welcome to ParkingChan ========\n");

        // Loop utama: terus berjalan selama pengguna ingin menambah kendaraan
        do {
            // Input jenis kendaraan
            System.out.print("Enter vehicle type (Motor/Mobil/Truk) : ");
            String jenis = scanner.nextLine();

            // Validasi jenis kendaraan
            if (!jenis.equalsIgnoreCase("motor") &&
                !jenis.equalsIgnoreCase("mobil") &&
                !jenis.equalsIgnoreCase("truk")) {
                System.out.println("Jenis kendaraan tidak valid! Silakan coba lagi.");
                continue;
            }

            // Membuat objek kendaraan
            Kendaraan kendaraan = new Kendaraan(jenis);
            double biaya;

            // Input metode durasi: manual atau berdasarkan waktu
            System.out.print("Enter Duration (Manual/Time): ");
            String metode = scanner.nextLine();

            if (metode.equalsIgnoreCase("Manual")) {
                // Input durasi langsung dalam jam
                System.out.print("Enter Duration (in hour): ");
                int durasi = scanner.nextInt();
                scanner.nextLine(); // membersihkan newline
                biaya = kendaraan.hitungBiaya(durasi);
            } else if (metode.equalsIgnoreCase("Time")) {
                // Input jam masuk dan jam keluar
                System.out.print("Enter entry time  : ");
                int jamMasuk = scanner.nextInt();
                System.out.print("Enter exit time   : ");
                int jamKeluar = scanner.nextInt();
                scanner.nextLine(); // membersihkan newline
                biaya = kendaraan.hitungBiaya(jamMasuk, jamKeluar);
            } else {
                System.out.println("Metode input tidak valid! Silakan coba lagi.");
                continue;
            }

            // Menampilkan ringkasan parkir untuk kendaraan ini
            kendaraan.tampilkanRingkasan(biaya);

            // Akumulasi total
            totalKendaraan++;
            totalSemuaBiaya += biaya;

            // Tanya apakah ingin menambah kendaraan lagi
            System.out.print("\nAdd another vehicle? (y/n): ");
            lanjut = scanner.nextLine();
            System.out.println();

        } while (lanjut.equalsIgnoreCase("y"));

        // Menampilkan ringkasan akhir: total kendaraan dan total biaya
        System.out.println("======== FINAL REPORT ========");
        System.out.println("Total Vehicle Final      : " + totalKendaraan);
        System.out.println("Total Parking Fees Final : " + totalSemuaBiaya);
        System.out.println("Thank You.....");

        scanner.close();
    }
}
