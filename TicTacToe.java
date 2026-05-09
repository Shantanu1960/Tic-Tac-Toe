import java.util.Random;
import java.util.Scanner;

public class TicTacToe {

    static char player1Symbol;
    static char player2Symbol;
    static int currentPlayer; // 1 or 2

    public static void main(String[] args) {
        performToss();
        displayPlayerInfo();
    }

    // Method to perform toss
    public static void performToss() {
        Random rand = new Random();
        int toss = rand.nextInt(2); // 0 or 1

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

    // Display result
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

    // Method to get valid slot input from human player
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
                    System.out.println("Invalid input! Please enter a number between 1 and 9.");
                }
            } catch (Exception e) {
                System.out.println("Invalid input! Please enter a valid integer.");
                scanner.nextLine(); // Clear invalid input
            }
        }

        return slot;
    }
}