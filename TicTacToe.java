import java.util.Random;
import java.util.Scanner;

public class TicTacToe {

    static char player1Symbol;
    static char player2Symbol;
    static int currentPlayer; // 1 or 2

    public static void main(String[] args) {

        performToss();
        displayPlayerInfo();

        // Get slot from player
        int slot = getUserMove();

        // Convert slot into row and column
        int row = getRow(slot);
        int column = getColumn(slot);

        // Display converted indices
        System.out.println("Selected Slot: " + slot);
        System.out.println("Row Index: " + row);
        System.out.println("Column Index: " + column);
    }

    // Method to perform toss
    public static void performToss() {
        Random rand = new Random();
        int toss = rand.nextInt(2);

        if (toss == 0) {
            currentPlayer = 1;
            player1Symbol = 'X';
            player2Symbol = 'O';
        } else {
            currentPlayer = 2;
            player2Symbol = 'X';
            player1Symbol = 'O';
        }
    }

    // Display player information
    public static void displayPlayerInfo() {

        System.out.println("Toss completed!");

        if (currentPlayer == 1) {
            System.out.println("Player 1 starts first.");
        } else {
            System.out.println("Player 2 starts first.");
        }

        System.out.println("Player 1 Symbol: " + player1Symbol);
        System.out.println("Player 2 Symbol: " + player2Symbol);
    }

    // Method to get valid user slot
    public static int getUserMove() {

        Scanner scanner = new Scanner(System.in);

        int slot = 0;
        boolean validInput = false;

        while (!validInput) {

            System.out.print("Enter slot number (1-9): ");

            try {

                slot = scanner.nextInt();

                if (slot >= 1 && slot <= 9) {
                    validInput = true;
                } else {
                    System.out.println("Invalid input! Enter number between 1 and 9.");
                }

            } catch (Exception e) {

                System.out.println("Invalid input! Enter integer value.");
                scanner.nextLine();
            }
        }

        return slot;
    }

    // Utility method to calculate row index
    public static int getRow(int slot) {
        return (slot - 1) / 3;
    }

    // Utility method to calculate column index
    public static int getColumn(int slot) {
        return (slot - 1) % 3;
    }
}