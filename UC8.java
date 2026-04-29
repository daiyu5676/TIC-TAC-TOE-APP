
public class UC8 {

    static boolean isHumanTurn = true;
    static boolean gameOver = false;

    public static void main(String[] args) {

        while (!gameOver) {

            if (isHumanTurn) {
                System.out.println("Human's Turn");

                // Call your human move logic here
                // Example:
                // humanMove();

            } else {
                System.out.println("Computer's Turn");

                // Call your UC7 method
                // computerMove();
            }

            // After every move → check game status
            if (checkWin() || checkDraw()) {
                gameOver = true;
                System.out.println("Game Over!");
            } else {
                // Switch turn
                isHumanTurn = !isHumanTurn;
            }
        }
    }

    // Dummy methods (replace with your actual UC implementations)

    static boolean checkWin() {
        return false; // replace with UC9 logic
    }

    static boolean checkDraw() {
        return false; // replace with UC10 logic
    }
}