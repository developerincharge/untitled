package arrays;

import java.util.Scanner;

public class TicTakToeExample {

    //  TICTACTOE EXAMPLE

    private static final char[][] board = new char[3][3];
    private static final Scanner scanner = new Scanner(System.in);


    public static void main(String[] args) {

        initializeBoard();
        printBoard();
        playGame();
        scanner.close();

    }
    private static void initializeBoard() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                board[i][j] = '-';

            }
        }
    }

    private static void printBoard() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.println(board[i][j]);
            }
            System.out.println();
        }
    }

    private static void playGame() {
        char currentPlayer = 'X';
        boolean gameOver = false;

        while (!gameOver) {
            System.out.println("Player " + currentPlayer + " 's turn: (enter row and col)' ");
            int row = scanner.nextInt();
            int col = scanner.nextInt();

            if (row < 0 || col < 0 || row >= 3 || col >= 3 || board[row][col] != '-') {
                System.out.println("This move is invalid, Try again. ");
            } else {
                board[row][col] = currentPlayer;
                printBoard();
                gameOver = checkWinner(currentPlayer);

                if (!gameOver) {
                    currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
                }
            }
        }
        System.out.println("Player " + currentPlayer + " won the game!");
    }

    private static boolean checkWinner(char player) {
        for (int i = 0; i < 3; i++) {
            // Check rows
            if (board[i][0] == player && board[i][1] == player && board[i][2] == player) {
                return true;
            }
            // Check columns
            if (board[0][i] == player && board[1][i] == player && board[2][i] == player) {
                return true;
            }
        }
        // check diagonals
        if (board[0][0] == player && board[1][1] == player && board[2][2] == player) {
            return true;
        }
        if (board[0][2] == player && board[1][1] == player && board[2][0] == player) {
            return true;
        }
        // Check for a tie
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (board[i][j] == '-') {
                    return false;
                }
              }
            }
            System.out.println("its a tie");
            return true;
        }

    }


