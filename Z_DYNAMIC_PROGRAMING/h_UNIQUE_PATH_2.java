import java.util.Arrays;

public  class h_UNIQUE_PATH_2{
    public static void main(String[] args) {
        System.out.println("\n\t UNIQUE PATH 2");

        int grid[][] ={{0,0,0},{0,1,0},{0,0,0}};
        int m  = grid.length;
        int n= grid[0].length;

        int[][] dp = new int[m][n];

        for (int[] row : dp) {
            Arrays.fill(row, -1);
        }

         System.out.println(UNIQUE_PATH_2(grid, dp, m - 1, n - 1));

          System.out.println("\n\t GRID ");
       for (int[] row : dp) {
        for (int num : row) {
            System.out.print(num + " ");
            }
            System.out.println();
        }






    }
    public static int UNIQUE_PATH_2(int grid[][],int dp[][],int m,int n){
       if(m<0 || n<0) return 0;
       if(m==0 && n==0) {
        dp[m][n]= 1;
        return 1;
       }

       if (grid[m][n] == 1) {
            return 0;
        }

       if(dp[m][n] !=-1){
        return dp[m][n];
       }

       int left =  UNIQUE_PATH_2(grid, dp, m, n-1);
       int up =  UNIQUE_PATH_2(grid, dp, m-1, n);

       dp[m][n] = left+up;

        return dp[m][n];
    }
    
}