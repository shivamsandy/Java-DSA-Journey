// package Z_DYNAMIC_PROGRAMING;

import java.util.Arrays;

// import oops_sort.c_student;

public class d_min_cost_stair {
    public static void main(String[] args) {

        int cost[] ={ 10,15,20};
        int n  = cost.length;
        int dp[] = new int[n+1];
        Arrays.fill(dp,-1);


        System.out.println(Min_cost_using_rec( n,cost));
        System.out.println(Min_cost_using_memoization( n,cost,dp));
        System.out.println(Min_cost_using_tabulation(cost));
        
    }
    public static int Min_cost_using_rec(int n,int cost[]){ //TLE
        //base case
        if(n==0 || n==1){
            return 0;
        }

        int onestep = cost[n-1] +Min_cost_using_rec(n-1,cost);
        int twostep = cost[n-2] +Min_cost_using_rec(n-2, cost);
         
        return Math.min(onestep, twostep);
         
    }
    


    public static int Min_cost_using_memoization(int n,int cost[],int dp[]){
           //base case
        if(n==0 || n==1){
            dp[n] =0;
            return 0;
        }
        if (dp[n] != -1)
            return dp[n];

        int onestep = cost[n-1] + Min_cost_using_memoization(n-1,cost,dp);
        int twostep = cost[n-2] + Min_cost_using_memoization(n-2, cost,dp);
        dp[n] = Math.min(onestep, twostep);
        return dp[n];
    }



    public static int Min_cost_using_tabulation(int cost[]){
        int n  =  cost.length;
        int dp[] = new int[n+1];
        dp[0] = 0;
        dp[1] = 0;
        for(int i=2;i<=n;i++){
            int onestep  = dp[i-1] +cost[i-1];
            int twostep  = dp[i-2] +cost[i-2];
            dp[n] = Math.min(onestep, twostep);
        }
        return dp[n];

    }
    
    public static int Min_cost_using_space_optimised(int cost[]){
        int n  =  cost.length;
       int ans =0;
        int  prev2 = 0;
        int prev1 = 0;
        for(int i =2;i<=n;i++){
              int onestep  = cost[i-1] + prev1;
            int twostep  = cost[i-2] +prev2;
            ans  =  Math.min(onestep, twostep);
            prev2 = prev1;
            prev1 = ans;
        }
        return ans;
         
    }








}
