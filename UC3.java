import java.util.Scanner;

public class UC3 {

    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int slot = getUserSlot();
        System.out.println("Slot entered: " + slot);

        scanner.close(); // close ONLY at the very end
    }

    static int getUserSlot() {
        System.out.print("Enter a slot number (1-9): ");
        return scanner.nextInt();
    }
}