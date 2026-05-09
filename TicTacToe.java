import java.util.Random;
import java.util.Scanner;

public class TicTacToe {

    // Player symbols
    static char player1Symbol;
    static char player2Symbol;

    // Current player
    static int currentPlayer;

    // Scanner object
    static Scanner scanner = new Scanner(System.in);

    // Tic Tac Toe board
    static char[][] board = {
            {' ', ' ', ' '},
            {' ', ' ', ' '},
            {' ', ' ', ' '}
    };

    public static void main(String[] args) {

        // Perform toss
        performToss();

        // Display player information
        displayPlayerInfo();

        // Display board
        displayBoard();

        // Get slot from player
        int slot = getUserMove();

        // Convert slot into row and column
        int row = getRow(slot);
        int column = getColumn(slot);

        // Validate move
        if (validateMove(row, column)) {

            // Place symbol
            placeMove(row, column);

            System.out.println("Move Accepted!");

        } else {

            System.out.println("Move Rejected!");
        }

        // Display updated board
        displayBoard();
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

        System.out.println("===== Toss Completed =====");

        if (currentPlayer == 1) {
            System.out.println("Player 1 starts first.");
        } else {
            System.out.println("Player 2 starts first.");
        }

        System.out.println("Player 1 Symbol: " + player1Symbol);
        System.out.println("Player 2 Symbol: " + player2Symbol);

        System.out.println();
    }

    // Display board
    public static void displayBoard() {

        System.out.println("Current Board:");

        for (int i = 0; i < 3; i++) {

            for (int j = 0; j < 3; j++) {

                System.out.print(" " + board[i][j] + " ");

                if (j < 2) {
                    System.out.print("|");
                }
            }

            System.out.println();

            if (i < 2) {
                System.out.println("---|---|---");
            }
        }

        System.out.println();
    }

    // Method to get valid slot input
    public static int getUserMove() {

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

    // Convert slot into row
    public static int getRow(int slot) {

        return (slot - 1) / 3;
    }

    // Convert slot into column
    public static int getColumn(int slot) {

        return (slot - 1) % 3;
    }

    // Validate move
    public static boolean validateMove(int row, int column) {

        // Boundary checking
        if (row < 0 || row > 2 || column < 0 || column > 2) {

            System.out.println("Invalid position! Out of bounds.");

            return false;
        }

        // Check if cell is empty
        if (board[row][column] != ' ') {

            System.out.println("Cell already occupied!");

            return false;
        }

        return true;
    }

    // Place move on board
    public static void placeMove(int row, int column) {

        if (currentPlayer == 1) {

            board[row][column] = player1Symbol;

        } else {

            board[row][column] = player2Symbol;
        }
    }
}