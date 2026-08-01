import java.util.Arrays;

public class g_UNIQUE_PATH_1 {
    public static void main(String[] args) {
        int m =3;
        int n  = 3;
        int[][] grid  =  new int [m][n];

        System.err.println( tabulation(grid,m,n));
        System.err.println( recursion(grid,m-1,n-1));

        int dp[][] =  new int[m+1][n+1];
        for(int i=0;i<m+1;i++){
            Arrays.fill(dp[i], -1);
        }

        System.out.println(memo(dp, m-1, n-1));

        
        System.out.println("\n\t GRID ");
       for (int[] row : grid) {
        for (int num : row) {
            System.out.print(num + " ");
            }
            System.out.println();
        }















    }
    public static int tabulation(int  grid[][],int m,int n){
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(i==0 || j==0){
                    grid[i][j] = 1;
                }else{
                    grid[i][j] = grid[i-1][j]+grid[i][j-1];
                }
            }

        }
        return grid[m-1][n-1];
    }

    public static int recursion(int grid[][],int m,int n){ // grid ka koi kam nhi hai
        if(m==0 || n==0){
            return 1;    
        }
        int down  = recursion(grid, m-1, n);
        int right =  recursion(grid, m, n-1);

         return (down+right);
    }


     public static int memo(int  dp[][],int m,int n){
        if(m==0 ||n==0){
            dp[m][n]=1;
            return 1;
        }
        if(dp[m][n] !=-1){
            return dp[m][n];
        }
        dp[m][n] = memo(dp, m-1, n) +memo(dp, m, n-1);
        return dp[m][n];
          
    }
}
