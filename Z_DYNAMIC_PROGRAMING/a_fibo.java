// package Z_DYNAMIC_PROGRAMING;

import java.util.Arrays;

public class a_fibo {
    public static void main(String[] args) {
        System.out.println("\n\t Fibonacci series");
        
        int n  = 5 ;
        int dp[] =  new int[n+1];
        Arrays.fill(dp,-1);

        

        System.out.println("fibo of "+n+ " with recur "+fibo_rec(n));
        System.out.println("fibo of "+n+ " with tabulation "+fibo_tab(n));
        System.out.println("fibo of "+n+ " with memoization "+fibo_memo(n ,dp));


         for(int x  : dp){
            System.out.print(x+" ");
        }

    }
    public static int fibo_rec(int n){
        if(n<=1)return n;
        return fibo_rec(n-1) +fibo_rec(n-2);
    }

    public static int fibo_tab(int n){
        if(n<= 1) return n;

        int dp[] =  new int[n+1];
        dp[0] = 0;
        dp[1] =1;
        for(int i=2;i<=n;i++){
            dp[i] = dp[i-1]+dp[i-2];
        }
        return dp[n];

    }

    public static int fibo_memo(int n  , int[] dp){

        if(n<=1){
            return n;
        }
        if(dp[n] != -1){
            return dp[n];
        }

        dp[n] =  fibo_memo(n-1, dp ) +fibo_memo(n-2, dp);

        return dp[n]; // yea line sab complete hone ke baad chlegi
    }
    


    
    
}
