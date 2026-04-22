package jawaban3;

import java.util.Random;

/**
 * Kelas LotreBoard merepresentasikan papan lotre gosok berukuran 4x5.
 * Papan memiliki 20 kotak, di mana 2 kotak berisi bom dan 18 kotak aman.
 * Pemain menebak posisi baris dan kolom untuk menggosok kotak.
 */
public class LotreBoard {
    private char[][] board;       // papan tampilan (* = belum dibuka, O = aman, X = bom)
    private boolean[][] revealed; // status apakah kotak sudah dibuka
    private int[][] data;         // data asli kotak (0 = aman, 1 = bom)

    private static final int ROWS = 4;
    private static final int COLS = 5;
    private static final int TOTAL_BOMS = 2;

    private int safeRevealed; // jumlah kotak aman yang sudah dibuka
    private boolean hitBomb;  // apakah pemain sudah mengenai bom

    // Constructor menginisialisasi papan dan langsung generate bom
    public LotreBoard() {
        board = new char[ROWS][COLS];
        revealed = new boolean[ROWS][COLS];
        data = new int[ROWS][COLS];
        safeRevealed = 0;
        hitBomb = false;

        // Inisialisasi semua kotak sebagai belum dibuka
        for (int i = 0; i < ROWS; i++) {
            for (int j = 0; j < COLS; j++) {
                board[i][j] = '*';
                revealed[i][j] = false;
                data[i][j] = 0;
            }
        }
        generateBoard();
    }

    /**
     * Menghasilkan papan dengan menempatkan 2 bom di posisi acak.
     */
    public void generateBoard() {
        Random rand = new Random();
        int bombPlaced = 0;

        while (bombPlaced < TOTAL_BOMS) {
            int r = rand.nextInt(ROWS);
            int c = rand.nextInt(COLS);
            // Pastikan posisi belum ada bom
            if (data[r][c] == 0) {
                data[r][c] = 1;
                bombPlaced++;
            }
        }
    }

    /**
     * Menampilkan papan saat ini ke layar.
     * * = belum dibuka, O = aman, X = bom ditemukan.
     */
    public void displayBoard() {
        for (int i = 0; i < ROWS; i++) {
            for (int j = 0; j < COLS; j++) {
                System.out.print(board[i][j] + " ");
            }
            System.out.println();
        }
    }

    /**
     * Memproses tebakan pemain pada posisi (row, col).
     * Mengembalikan true jika kotak aman, false jika mengenai bom.
     * Juga menangani kasus kotak sudah dibuka sebelumnya.
     */
    public boolean guess(int row, int col) {
        // Validasi apakah posisi dalam batas papan
        if (row < 0 || row >= ROWS || col < 0 || col >= COLS) {
            System.out.println("Posisi tidak valid! Baris: 0-" + (ROWS - 1) + ", Kolom: 0-" + (COLS - 1));
            return true; // tidak dihitung sebagai bom, biarkan pemain menebak ulang
        }

        // Cek apakah kotak sudah pernah dibuka
        if (revealed[row][col]) {
            System.out.println("Kotak telah dibuka sebelumnya!");
            return true;
        }

        // Buka kotak
        revealed[row][col] = true;

        if (data[row][col] == 1) {
            // Pemain mengenai bom
            board[row][col] = 'X';
            hitBomb = true;
            System.out.println("BOOM! Anda menemukan bom! Permainan berakhir.");
            return false;
        } else {
            // Kotak aman
            board[row][col] = 'O';
            safeRevealed++;
            System.out.println("Kotak Aman");
            return true;
        }
    }

    /**
     * Mengecek apakah permainan sudah selesai.
     * Selesai jika pemain mengenai bom atau berhasil membuka semua 18 kotak aman.
     */
    public boolean isGameOver() {
        // Jika pemain mengenai bom
        if (hitBomb) {
            return true;
        }
        // Jika semua kotak aman sudah dibuka (total kotak - jumlah bom)
        if (safeRevealed == (ROWS * COLS - TOTAL_BOMS)) {
            return true;
        }
        return false;
    }

    /**
     * Mengecek apakah pemain menang (semua kotak aman terbuka tanpa mengenai bom).
     */
    public boolean isWin() {
        return !hitBomb && safeRevealed == (ROWS * COLS - TOTAL_BOMS);
    }
}
