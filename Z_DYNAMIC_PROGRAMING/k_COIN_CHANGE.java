import java.util.Arrays;

public class k_COIN_CHANGE {
    public static void main(String[] args) {
        int amount = 11;
        int coins[] = { 1, 2, 5 };
        int n = coins.length;

        int[][] dp = new int[n][amount + 1];

        for(int i = 0; i < n; i++){
            Arrays.fill(dp[i], -1);
        }


        int ans  = recur_FindNOfCOINS_memo(amount, coins, n - 1,dp);
         if(ans >= 100000){ //  handdle  the edge case like coin is only 3 and target is 5
            System.out.println(-1);
        } else {
            System.out.println(ans);
        }




    }
    
    public static int recur_FindNOfCOINS(int amount, int coins[], int index) {  // TLE

        if (amount == 0) { // target achieved
            return 0;
        }
        // No coins left
        if (index < 0) {
            return Integer.MAX_VALUE;
        }

        int pick = Integer.MAX_VALUE;
        // Pick only when coin can fit
        //   int pick = 100000;

    if(coins[index] <= amount){
        pick = 1 + recur_FindNOfCOINS(
            amount - coins[index],
            coins,
            index
        );
    }
        // Don't pick current coin
        int no_pick = recur_FindNOfCOINS(
                amount,
                coins,
                index - 1);

        return Math.min(pick, no_pick);
    }

       public static int recur_FindNOfCOINS_memo(
            int amount,
            int coins[],
            int index,
            int dp[][]) {

        if(amount == 0){
            return 0;
        }

        if(index < 0){
            return 100000;
        }

        if(dp[index][amount] != -1){
            return dp[index][amount];
        }

        int pick = 100000;

        if(coins[index] <= amount){

            pick = 1 + recur_FindNOfCOINS_memo(
                    amount - coins[index],
                    coins,
                    index,
                    dp
            );
        }

        int no_pick = recur_FindNOfCOINS_memo(
                amount,
                coins,
                index - 1,
                dp
        );

        dp[index][amount] = Math.min(pick, no_pick);

        return dp[index][amount];
    }
}
