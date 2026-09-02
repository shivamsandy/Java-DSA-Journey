// package j_0;

public class j_knapsack {
    public static void main(String[] args) {
        int capacity  =  5;
        int val[]  = {10,40,30,50};
        int weight[]  = {5,4,2,3};
        int n  =  weight.length;
        int dp[][] =  new int[n][capacity+1];
        for(int i =0;i<n;i++){
            for(int j  =0;j<capacity+1;j++){
                dp[i][j] =-1;
            }
        }


        int x  =   recur(capacity,n-1,val,weight);
        System.out.println(x);


        System.out.println(r_dp(capacity, n-1, val, weight, dp));

        
    }
    public static int recur(int capacity , int index,  int val[],int weight[]){
        if(capacity ==0) return 0; 
        if(index==0){
            if(weight[index]<=capacity){
                return val[index];
            }else{
                return 0;
            }
        }
        int pick = 0;
        if(weight[index]<=capacity){
            pick  =  val[index] + recur(capacity-weight[index], index-1, val, weight);
        }
        int no_pick  = recur(capacity, index-1, val, weight);

        return Math.max(pick, no_pick);

    }

     public static int r_dp(int capacity , int index,  int val[],int weight[],int dp[][]){
        if(capacity ==0){
            dp[index][capacity] = 0;
            return 0;
        }

        if(index==0){
            if(weight[index]<=capacity){
                dp[index][capacity] = val[index];
                return val[index];
            }else{
                 dp[index][capacity] = 0;
                return 0;
            }
        }
        if(dp[index][capacity]!=-1){
            return dp[index][capacity];
        }

        int pick = 0;
        if(weight[index]<=capacity){
            pick  =  val[index] + r_dp(capacity-weight[index], index-1, val, weight,dp);
        }
        int no_pick  = r_dp(capacity, index-1, val, weight,dp);

        dp[index][capacity] =  Math.max(pick, no_pick);

        return dp[index][capacity];

    }

    
}
