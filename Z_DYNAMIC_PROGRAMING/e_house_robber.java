import java.util.Arrays;

public class e_house_robber {
    public static void main(String[] args) {
        System.out.println("\n HOUSE ROBBER \n");
        int arr[] ={2,7,9,3,1};
        int index  =  arr.length-1;
        int dp [] =  new int[arr.length];
        System.out.println(By_tabulation(arr));
        Arrays.fill(dp, -1);
        
        System.out.println(By_recur(arr,index));
        System.out.println(By_memo(arr,index,dp));
        System.out.println(By_space_optimized(arr));

        // for(int x: dp) System.err.println( x);
 



    }
    public static int By_recur(int arr[] ,int index){ //  THIS GIVE YOU TLE
        if(index ==0){
            return arr[0];
        }
        if(index ==-1) return 0;

        int pick =  arr[index] + By_recur(arr,index-2);

        int no_pick =  By_recur(arr,index-1);

        int ans =  Math.max(pick, no_pick);

        return ans;
    }



    public static int By_memo(int arr[] ,int index ,int dp[]){
        if(index ==0){
            dp[0] = arr[0];
            return arr[0];
        }
        if(index <0) return 0;

        if(dp[index] !=-1){
            return dp[index];
        }

        int pick =  arr[index] + By_memo(arr,index-2 ,dp);
        
        int no_pick =  By_memo(arr,index-1,dp);

        dp[index] =  Math.max(pick, no_pick);

        return dp[index];
    }

     public static int By_tabulation(int arr[] ){
         int n  =  arr.length;
        int dp[] =  new int [n+1];

        dp[0] = 0;
        dp[1] =arr[0];

        for(int state =2;state<n+1;state++){
            int pick  =     arr[state-1] +dp[state-2];
            int no_pick  =  0+dp[state-1];
            dp[state] =Math.max(pick, no_pick);
        }


        return dp[n];
    }
    public static int By_tabulation_0_based_indexing(int arr[]) {

    int n = arr.length;

    if (n == 0) return 0;
    if (n == 1) return arr[0];

    int dp[] = new int[n];

    dp[0] = arr[0];
    dp[1] = Math.max(arr[0], arr[1]);

    for (int i = 2; i < n; i++) {

        int pick = arr[i] + dp[i - 2];
        int no_pick = dp[i - 1];

        dp[i] = Math.max(pick, no_pick);
    }

    return dp[n - 1];
}
 
    public static int By_space_optimized(int arr[]) {

    int n = arr.length;

    int prev2 = 0;       // dp[0]
    int prev1 = arr[0];  // dp[1]

    for (int state = 2; state <= n; state++) {

        int pick = arr[state - 1] + prev2;
        int notPick = prev1;

        int curr = Math.max(pick, notPick);

        prev2 = prev1;
        prev1 = curr;
    }

    return prev1;
}


    
}
