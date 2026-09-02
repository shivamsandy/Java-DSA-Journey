import java.util.Arrays;

public class l_perfect_square {
    public static void main(String[] args) {
        int n  =  12;

        System.out.println("no of square = "+helper(n));
        
        int dp[] =  new int[n+1];
        Arrays.fill(dp, -1);
        
        System.out.println("no of square = "+helper_MEMO(n,dp));


    }

    public static int helper(int n){ //  THIS SOLUTION MIGHT GIVE YOU TLE  plain recursion hai 
        int min_count  =  Integer.MAX_VALUE;
        if(n<=3){
            return n;
        }
        int a  = (int)Math.sqrt(n);
        if(a*a==n){
            return 1;
        }
        for(int i=1;i*i<=n;i++){
            int result = 1 +helper(n-i*i);
            min_count = Math.min(min_count,result);
        }
        return min_count;
    }




        public static int helper_MEMO(int n ,int dp[]){ //    recursion with dp 
        int min_count  =  Integer.MAX_VALUE;
        if(n<=3){  // BASE case
            return n;
        }

        int a  = (int)Math.sqrt(n); //  check a perfect square
        if(a*a==n){
            return 1;
        }



        if(dp[n]!=-1){  // check dp
            return dp[n];
        }


        for(int i=1;i*i<=n;i++){
            int result = 1 +helper_MEMO(n-i*i,dp);
            min_count = Math.min(min_count,result); //  track the min count
        }



        dp[n] = min_count;
        return dp[n];
    }
    
}
