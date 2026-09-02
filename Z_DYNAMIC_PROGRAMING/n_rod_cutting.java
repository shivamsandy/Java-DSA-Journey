public class n_rod_cutting {
    public static void main(String[] args) {
        int price[] = {2, 5, 7};
        int rodLength = 3;

        int dp[][] =  new int [rodLength+1][price.length];

            for(int i=0;i<rodLength+1;i++){
            for(int j=0;j<price.length;j++){
                dp[i][j] =-1;
            }
        }



        
        int ans  =  recur_max_earn_memo(price,rodLength,price.length-1 ,dp);
        System.out.println(ans);
    }



    // public static int recur_max_earn(int price[],int rodLength,int index){
    //     if(rodLength ==0){
    //         return 0;
    //     }
    //     if(index<0){
    //         return 0;
    //     }
    //     int piece_length  =  index+1;
    //     int pick  = 0;
    //     if(piece_length<=rodLength){
    //         pick  =  price[index] + recur_max_earn(price, rodLength-piece_length, index);
    //     }
    //     int no_pick  =  recur_max_earn(price, rodLength, index-1);
    //     return Math.max(pick,no_pick);
    // }

    
    public static int recur_max_earn_memo(int price[],int rodLength,int index, int dp[][]){
        if(rodLength ==0){
            return 0;
        }
        if(index<0){
            return 0;
        }
        if(dp[rodLength][index]!=-1){
            return dp[rodLength][index]  ;
        }
        int piece_length  =  index+1;
        int pick  = 0;

        if(piece_length<=rodLength){
            pick  =  price[index] + recur_max_earn_memo(price, rodLength-piece_length, index,dp);
        }
        int no_pick  =  recur_max_earn_memo(price, rodLength, index-1,dp);


        dp[rodLength][index]  =  Math.max(pick,no_pick);

        return dp[rodLength][index] ;
    }
     
}
