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

        // Display player details
        displayPlayerInfo();

        // Display empty board
        displayBoard();

        // Get player move
        int slot = getUserMove();

        // Convert slot into row and column
        int row = getRow(slot);
        int column = getColumn(slot);

        // Validate move
        if (validateMove(row, column)) {

            // Get current symbol
            char symbol = getCurrentPlayerSymbol();

            // Place move
            placeMove(row, column, symbol);

            System.out.println("Move Accepted!");

        } else {

            System.out.println("Move Rejected!");
        }

        // Display updated board
        displayBoard();
    }

    // Perform toss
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

    // Get valid user move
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

    // Convert slot into row index
    public static int getRow(int slot) {

        return (slot - 1) / 3;
    }

    // Convert slot into column index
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

    // Get current player symbol
    public static char getCurrentPlayerSymbol() {

        if (currentPlayer == 1) {

            return player1Symbol;

        } else {

            return player2Symbol;
        }
    }

    // UC6 - Place symbol on board
    public static void placeMove(int row, int column, char symbol) {

        board[row][column] = symbol;
    }
}