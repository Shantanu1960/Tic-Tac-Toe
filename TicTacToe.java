import java.util.Random;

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
}