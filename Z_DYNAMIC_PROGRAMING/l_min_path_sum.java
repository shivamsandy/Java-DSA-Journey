public class l_min_path_sum {
    public static void main(String[] args) {
        int grid[][] = {{1,3,1},{1,5,1},{4,2,1}};


        int m =  grid.length;
        int n  =  grid[0].length;
        
        int ans   =  recur(grid,m-1,n-1);
        
        
        if(ans != Integer.MAX_VALUE){
            System.out.println(ans);
        }
        int dp[][] = new int[m][n];
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                dp[i][j]=-1;
            }
        }
        int x   =  recur_memo(grid,m-1,n-1,dp);
         if(ans != Integer.MAX_VALUE){
            System.out.println(x);
        }




    }
    public static int recur(int grid[][],int row, int col){ //  this is recursion
        if(row < 0 || col < 0){
            return 1000000;
        }
        if(row==0 && col==0){
            return grid[0][0];
        }


        // move up
        int up  =  grid[row][col] + recur(grid, row-1, col);
        int left  =  grid[row][col] + recur(grid, row, col-1);

        return Math.min(up, left);
        


    }
    public static int recur_memo(int grid[][],int row, int col,int dp[][]){ //  this is recursion
        if(row < 0 || col < 0){
            return 1000000;
        }
        if(row==0 && col==0){
            dp[row][col] =  grid[0][0];
            return grid[0][0];
        }
        if(dp[row][col] != -1){
            return dp[row][col];
        }


        // move up
        int up  =  grid[row][col] + recur_memo(grid, row-1, col,dp);
        int left  =  grid[row][col] + recur_memo(grid, row, col-1,dp);

        dp[row][col]  = Math.min(up, left);

        
        return dp[row][col];

    }
}
