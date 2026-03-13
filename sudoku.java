import java.util.Scanner;

public class SudokuGame {

    static int[][] board = {
        {5,3,0,0,7,0,0,0,0},
        {6,0,0,1,9,5,0,0,0},
        {0,9,8,0,0,0,0,6,0},
        {8,0,0,0,6,0,0,0,3},
        {4,0,0,8,0,3,0,0,1},
        {7,0,0,0,2,0,0,0,6},
        {0,6,0,0,0,0,2,8,0},
        {0,0,0,4,1,9,0,0,5},
        {0,0,0,0,8,0,0,7,9}
    };

    static Scanner sc = new Scanner(System.in);

    public static void printBoard() {
        for (int i = 0; i < 9; i++) {
            if (i % 3 == 0 && i != 0)
                System.out.println("---------------------");

            for (int j = 0; j < 9; j++) {
                if (j % 3 == 0 && j != 0)
                    System.out.print("| ");

                System.out.print(board[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static boolean isValid(int row, int col, int num) {

        for (int i = 0; i < 9; i++) {
            if (board[row][i] == num)
                return false;
        }

        for (int i = 0; i < 9; i++) {
            if (board[i][col] == num)
                return false;
        }

        int boxRow = row - row % 3;
        int boxCol = col - col % 3;

        for (int i = boxRow; i < boxRow + 3; i++) {
            for (int j = boxCol; j < boxCol + 3; j++) {
                if (board[i][j] == num)
                    return false;
            }
        }

        return true;
    }

    public static boolean isComplete() {
        for (int i = 0; i < 9; i++)
            for (int j = 0; j < 9; j++)
                if (board[i][j] == 0)
                    return false;
        return true;
    }

    public static void main(String[] args) {

        while (!isComplete()) {
            printBoard();

            System.out.println("\nEnter row (1-9): ");
            int row = sc.nextInt() - 1;

            System.out.println("Enter column (1-9): ");
            int col = sc.nextInt() - 1;

            System.out.println("Enter number (1-9): ");
            int num = sc.nextInt();

            if (board[row][col] != 0) {
                System.out.println("Cell already filled!");
            }
            else if (isValid(row, col, num)) {
                board[row][col] = num;
            }
            else {
                System.out.println("Invalid move!");
            }
        }

        System.out.println("\nSudoku Completed!");
        printBoard();
    }
}
