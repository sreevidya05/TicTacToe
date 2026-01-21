import java.util.Scanner;

public class TicTacToe {

    // ===================== CONSTANTS =====================
    private static final int SIZE = 3;
    private static final char EMPTY = ' ';
    private static final char PLAYER_X = 'X';
    private static final char PLAYER_O = 'O';

    // ===================== GAME STATE =====================
    private static char[][] board = new char[SIZE][SIZE];
    private static Scanner scanner = new Scanner(System.in);

    private static String playerXName;
    private static String playerOName;

    // ===================== MAIN =====================
    public static void main(String[] args) {

        printWelcome();
        getPlayerNames();

        boolean playAgain;
        do {
            initializeBoard();
            playGame();
            playAgain = askPlayAgain();
        } while (playAgain);

        System.out.println("\nThank you for playing Tic Tac Toe!");
    }

    // ===================== GAME FLOW =====================
    private static void playGame() {
        char currentPlayer = PLAYER_X;
        int movesPlayed = 0;

        while (true) {
            printBoard();
            takeTurn(currentPlayer);
            movesPlayed++;

            // Check winner first
            if (checkWinner(currentPlayer)) {
                printBoard();
                System.out.println("\n" + getPlayerName(currentPlayer) + " wins the game!");
                break;
            }

            // Check draw
            if (movesPlayed == SIZE * SIZE) {
                printBoard();
                System.out.println("\nThe game is a draw!");
                break;
            }

            currentPlayer = switchPlayer(currentPlayer);
        }
    }

    // ===================== PLAYER INPUT =====================
    private static void getPlayerNames() {
        System.out.print("Enter Player 1 name (X): ");
        playerXName = scanner.nextLine().trim();

        System.out.print("Enter Player 2 name (O): ");
        playerOName = scanner.nextLine().trim();

        System.out.println("\nWelcome " + playerXName + " (X) and " + playerOName + " (O)!");
    }

    private static void takeTurn(char symbol) {
        int row, col;

        while (true) {
            System.out.print(getPlayerName(symbol) + " (" + symbol + "), enter row and column: ");

            if (!scanner.hasNextInt()) {
                System.out.println("Invalid input. Enter numbers only.");
                scanner.nextLine();
                continue;
            }

            row = scanner.nextInt();

            if (!scanner.hasNextInt()) {
                System.out.println("Invalid input. Enter two numbers.");
                scanner.nextLine();
                continue;
            }

            col = scanner.nextInt();
            scanner.nextLine(); // clear buffer

            if (isValidMove(row, col)) {
                board[row][col] = symbol;
                break;
            } else {
                System.out.println("Invalid move. Cell occupied or out of range.");
            }
        }
    }

    // ===================== BOARD =====================
    private static void initializeBoard() {
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                board[i][j] = EMPTY;
            }
        }
    }

    private static void printBoard() {
        System.out.println("\nCurrent Board:");
        System.out.print("  ");
        for (int i = 0; i < SIZE; i++) {
            System.out.print(i + " ");
        }
        System.out.println();

        for (int i = 0; i < SIZE; i++) {
            System.out.print(i + " ");
            for (int j = 0; j < SIZE; j++) {
                System.out.print(board[i][j]);
                if (j < SIZE - 1) {
                    System.out.print("|");
                }
            }
            System.out.println();
            if (i < SIZE - 1) {
                System.out.println("  -----");
            }
        }
    }

    // ===================== VALIDATION =====================
    private static boolean isValidMove(int row, int col) {
        return row >= 0 && row < SIZE &&
               col >= 0 && col < SIZE &&
               board[row][col] == EMPTY;
    }

    // ===================== WIN CHECK =====================
    private static boolean checkWinner(char symbol) {

        for (int i = 0; i < SIZE; i++) {
            if (checkRow(i, symbol) || checkColumn(i, symbol)) {
                return true;
            }
        }

        return checkMainDiagonal(symbol) || checkAntiDiagonal(symbol);
    }

    private static boolean checkRow(int row, char symbol) {
        for (int col = 0; col < SIZE; col++) {
            if (board[row][col] != symbol) return false;
        }
        return true;
    }

    private static boolean checkColumn(int col, char symbol) {
        for (int row = 0; row < SIZE; row++) {
            if (board[row][col] != symbol) return false;
        }
        return true;
    }

    private static boolean checkMainDiagonal(char symbol) {
        for (int i = 0; i < SIZE; i++) {
            if (board[i][i] != symbol) return false;
        }
        return true;
    }

    private static boolean checkAntiDiagonal(char symbol) {
        for (int i = 0; i < SIZE; i++) {
            if (board[i][SIZE - 1 - i] != symbol) return false;
        }
        return true;
    }

    // ===================== UTILITIES =====================
    private static char switchPlayer(char current) {
        return current == PLAYER_X ? PLAYER_O : PLAYER_X;
    }

    private static String getPlayerName(char symbol) {
        return symbol == PLAYER_X ? playerXName : playerOName;
    }

    private static boolean askPlayAgain() {
        System.out.print("\nDo you want to play again? (yes/no): ");
        return scanner.nextLine().equalsIgnoreCase("yes");
    }

    private static void printWelcome() {
        System.out.println("=================================");
        System.out.println("        TIC TAC TOE GAME");
        System.out.println("=================================");
        System.out.println("Instructions:");
        System.out.println("- Enter move as: row column");
        System.out.println("- Row and column values range from 0 to 2");
        System.out.println("- First player uses X");
        System.out.println();
    }
}
