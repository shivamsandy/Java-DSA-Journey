public class j_K_KNIGHT {

    static int count = 0;
    

    public static void main(String[] args) {

        int n = 3;
        char[][] board = new char[n][n];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                board[i][j] = 'X';
            }
        }

        Knight(board, 0, 0);

        System.out.println("Total valid combinations = " + count);
    }

    public static void Knight(char[][] board, int row, int col) {

        int n = board.length;

        // Reached end of board
        if (row == n) {
            display(board);
            count++;
            return;
        }

        int nextRow = row;
        int nextCol = col + 1;

        if (nextCol == n) {
            nextRow = row + 1;
            nextCol = 0;
        }

        // Choice 1: Place Knight
        if (is_safe(board, row, col)) {

            board[row][col] = 'K';

            Knight(board, nextRow, nextCol);

            board[row][col] = 'X';   // Backtracking
        }

        // Choice 2: Do not place Knight
        Knight(board, nextRow, nextCol);
    }

    public static boolean is_safe(char[][] board, int row, int col) {

        int n = board.length;

        int[][] moves = {
            {-2, -1}, {-2, 1},
            {-1, -2}, {-1, 2},
            {1, -2},  {1, 2},
            {2, -1},  {2, 1}
        };

        for (int[] move : moves) {

            int i = row + move[0];
            int j = col + move[1];

            if (i >= 0 && i < n &&
                j >= 0 && j < n &&
                board[i][j] == 'K') {

                return false;
            }
        }

        return true;
    }

    static void display(char[][] board) {

        System.out.println("Combination " + (count + 1));

        for (int i = 0; i < board.length; i++) {

            for (int j = 0; j < board.length; j++) {

                System.out.print(board[i][j] + " ");
            }

            System.out.println();
        }

        System.out.println();
    }
}