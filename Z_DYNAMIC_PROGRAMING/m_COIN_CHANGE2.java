// QUESTION IS BASICALLY HOW MANY WAYS THAT WE CAN ACHIVE AMOUNT 5
public class m_COIN_CHANGE2 {
    static int counnt =0;
    public static void main(String[] args) {
           int amount = 5;
        int coins[] = { 1, 2, 5 };
        int n = coins.length;
        int dp[][] =  new int [amount+1][n];
        
        for(int i=0;i<amount+1;i++){
            for(int j=0;j<n;j++){
                dp[i][j] =-1;
            }
        }
 


        int ans  =  coin_change2_memo(coins, amount, n-1,dp); 

     System.out.println(ans);










    }
    public static int coin_change2_(int coins[] ,int amount , int index){
        if(amount==0){
            return 1;
        }
        if(index<0){
            return 0; 
        }
        int pick  =  0;

        if(coins[index]<=amount){
             pick  =  coin_change2(coins, amount-coins[index], index);
        }
        int no_pick  =  coin_change2(coins, amount, index-1);
        return pick + no_pick;
    }   

      
    
    
    public static int coin_change2_memo(int coins[] ,int amount , int index,int dp[][]){
       
        if(amount==0){  
            return 1;
        }
        if(index<0){
            return 0; 
        }
        if(dp[amount][index]!=-1){
            return dp[amount][index];
        }

        int pick  =  0;

        if(coins[index]<=amount){
             pick  =  coin_change2_memo(coins, amount-coins[index], index,dp);
        }
        int no_pick  =  coin_change2_memo(coins, amount, index-1,dp);

        dp[amount][index] = pick +no_pick;

        return dp[amount][index];
    }   
    
}
