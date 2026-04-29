
public class UC5 {

    // 3x3 board initialized with empty cells '-'
    static char[][] board = {
        {'-', '-', '-'},
        {'-', '-', '-'},
        {'-', '-', '-'}
    };

   
    public static void main(String[] args) {

        // Test cases
        System.out.println(isValidMove(1, 1)); // true (empty & valid)
        board[1][1] = 'X';                     // simulate a move
        System.out.println(isValidMove(1, 1)); // false (already filled)
        System.out.println(isValidMove(3, 0)); // false (out of bounds)
        System.out.println(isValidMove(-1, 2)); // false (out of bounds)
    }

   
    
    static boolean isValidMove(int row, int col) {

        // Boundary checking
        if (row < 0 || row > 2 || col < 0 || col > 2) {
            return false;
        }

        // Check if cell is empty
        if (board[row][col] != '-') {
            return false;
        }

        return true;
    }
}