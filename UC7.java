import java.util.Random;


public class UC7 {

    static char[][] board = {
        {'-', '-', '-'},
        {'-', '-', '-'},
        {'-', '-', '-'}
    };

    static char computerSymbol = 'O';
    static Random rand = new Random();

    public static void main(String[] args) {
        computerMove();
        printBoard();
    }

    /**
     * Generates random slot values until a valid move is found,
     * then places the computer symbol on the board.
     */
    static void computerMove() {

        int row, col;

        while (true) {
            // Generate slot from 1 to 9
            int slot = rand.nextInt(9) + 1;

            // Convert slot → row, col
            row = (slot - 1) / 3;
            col = (slot - 1) % 3;

            // Check if empty
            if (board[row][col] == '-') {
                board[row][col] = computerSymbol;
                break;
            }
        }
    }

    // Helper to print board (optional but useful)
    static void printBoard() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(board[i][j] + " ");
            }
            System.out.println();
        }
    }
}