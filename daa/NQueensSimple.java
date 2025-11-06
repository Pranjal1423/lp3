import java.util.*;

public class NQueensSimple {
    static int n;
    static int[][] board;

    // Check if placing a queen at (r, c) is safe
    static boolean isSafe(int r, int c) {
        // Check row and column
        for (int i = 0; i < n; i++) {
            if (board[r][i] == 1 || board[i][c] == 1)
                return false;
        }

        // Check diagonals
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (Math.abs(r - i) == Math.abs(c - j) && board[i][j] == 1)
                    return false;
            }
        }
        return true;
    }

    // Backtracking function
    static boolean solve(int row, int fixedRow) {
        if (row == n)
            return true;

        // Skip the row where the first queen is already placed
        if (row == fixedRow)
            return solve(row + 1, fixedRow);

        for (int col = 0; col < n; col++) {
            if (isSafe(row, col)) {
                board[row][col] = 1;

                if (solve(row + 1, fixedRow))
                    return true;

                board[row][col] = 0; // backtrack
            }
        }
        return false;
    }

    // Print the chessboard
    static void printBoard() {
        System.out.println("\nSolution:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(board[i][j] == 1 ? "Q " : ". ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter n: ");
        n = sc.nextInt();

        board = new int[n][n];

        System.out.print("Enter first queen row (1-based): ");
        int r = sc.nextInt() - 1;
        System.out.print("Enter first queen col (1-based): ");
        int c = sc.nextInt() - 1;

        board[r][c] = 1; // place first queen

        if (solve(0, r))
            printBoard();
        else
            System.out.println("No valid arrangement possible.");
    }
}


//https://docs.google.com/document/d/1zV6JYc4gweUn-rrjPfnKgQS1YpHMuQ7BqUZQW-kEIok/edit?usp=sharing