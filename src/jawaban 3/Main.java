package jawaban3;

import java.util.Scanner;

/**
 * Kelas utama yang menjalankan permainan Lotre Gosok.
 * Pemain menebak posisi baris dan kolom untuk menggosok kotak.
 * Permainan berakhir jika pemain mengenai bom atau membuka semua kotak aman.
 */
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Inisialisasi papan lotre
        LotreBoard lotreBoard = new LotreBoard();

        System.out.println("Welcome to E-Lottery Gosok");
        lotreBoard.displayBoard();

        // Loop permainan: terus berjalan sampai game over
        while (!lotreBoard.isGameOver()) {
            System.out.print("\nMasukkan tebakan anda (baris dan kolom) : ");
            int row = scanner.nextInt();
            int col = scanner.nextInt();

            // Proses tebakan pemain
            lotreBoard.guess(row, col);

            // Tampilkan papan setelah tebakan
            lotreBoard.displayBoard();
        }

        // Tampilkan hasil akhir permainan
        if (lotreBoard.isWin()) {
            System.out.println("\nSelamat anda menang!");
        } else {
            System.out.println("\nGame Over! Anda kalah.");
        }

        scanner.close();
    }
}
