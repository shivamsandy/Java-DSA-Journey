// package Z_DYNAMIC_PROGRAMING;

public class c_count_bit {
    public static void main(String[] args) {
        int n  =  2;
        int ans[] =  new int [n+1];
        for(int i =0;i<=n;i++){
            ans[i] = countbit(i);
        }

        for(int x:ans){
            System.out.println(x);
        }
    }
    public static int countbit(int num){
        int count  =0;
        while(num!=0){
            num  =  num &(num-1);
            count++;

        }
        return count;
    }
    public static int[] count_bit_dp(int n){
        int dp[] =  new int[n+1];

        for(int i=0;i<=n;i++){
            dp[i] = dp[i>>1] +(i&1);
        }
        return dp;
    }
    
}
