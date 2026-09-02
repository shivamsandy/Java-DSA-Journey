/*
  place n queen in such a way that no one queen can target each other


 */


public class g_nQueen {
    static int count =0;
    public static void main(String[] args) {
        // long start = System.nanoTime();

        System.out.println("\n\n N-Queen \n");

        int n  =8;
        char[][] board = new char[n][n];

        for(int i=0;i<n;i++){ //  traveled in the board and filled X
            for(int j=0;j<n;j++){
                board[i][j]='X';
            }
        }

        queen(board, 0);
        // System.out.println("total no of ways = "+count);

        // long end = System.nanoTime();

// System.out.println("Execution Time: " + (end - start) / 1_000_000.0 + " ms");

    }
    static void queen(char[][] board ,int row){
        int n  =board.length;

        if(row==n){  //  BASE CASE
              display(board); // or you can print the board
              count++;
            return;
        }

         for(int j=0;j<n;j++){
            if(isSafe(board,row,j)){
                board[row][j] ='Q';

                queen(board, row+1);   // now find the next row in where queen can we placed
                board[row][j] ='X';  //  backtrack and check other posiblities
            }
         }
    }




    static boolean isSafe( char[][] board ,int row ,int col){
        int n = board.length;

        //check row
        for(int j=0;j<n;j++){
            if(board[row][j] =='Q') return false;
        }
        //check col
         for(int i=0;i<n;i++){
            if(board[i][col] =='Q') return false;
        }
        int i  =row;
        int j  =col;
        //check nort-east
        while (i>=0 && j<n) {
            if(board[i][j]=='Q') return false;   
            i--;
            j++;

        }
        //check south-
         i  =row;
         j  =col;
        while (i<n && j<n) {
            if(board[i][j]=='Q') return false;   
            i++;
            j++;
            
        }
           //check south-west
         i  =row;
         j  =col;
        while (i<n && j>=0) {
            if(board[i][j]=='Q') return false;   
            i++;
            j--;
            
        }
           //check nort-west
         i  =row;
        j  =col;
        while (i>=0 && j>=0) {
            if(board[i][j]=='Q') return false;   
            i--;
            j--;
            
        }



        return true;
    }

    static void display(char[][] board) {  // this is CHATGPT

    int n = board.length;

    // Column numbers
    System.out.print("     ");
    for (int j = 0; j < n; j++) {
        System.out.printf(" %d  ", j + 1);
    }
    System.out.println();

    // Top border
    System.out.print("    +");
    for (int j = 0; j < n; j++) {
        System.out.print("---+");
    }
    System.out.println();

    // Board
    for (int i = 0; i < n; i++) {

        // Row number
        System.out.printf(" %2d |", i + 1);

        for (int j = 0; j < n; j++) {

            if (board[i][j] == 'Q') {
                System.out.print(" Q |");
            } else {
                System.out.print("   |");
            }
        }

        System.out.println();

        // Horizontal border
        System.out.print("    +");
        for (int j = 0; j < n; j++) {
            System.out.print("---+");
        }
        System.out.println();
    }

    System.out.println();
}


}
