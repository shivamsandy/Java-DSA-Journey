// import java.lang.reflect.Array;
import java.util.Arrays;

public class f_HOUSE_ROBBER_2 {
    public static void main(String[] args) {

        int arr[] =  {1,2,3,1};
        int index  =  arr.length-1;

        int dp[] =  new int[arr.length];
        Arrays.fill(dp, -1);

        System.out.println(HOUSE_robber_1(arr, dp,index ));
        System.out.println();
        for(int x:dp)System.err.print(x+" ");
        

          // GO TO LEETCODE I HAVE SOLVE THERE 
          
        
    }
    public static int HOUSE_robber_1(int arr[], int dp[] ,int index){
        
        if(index ==0){
            dp[index] = arr[0];
            return arr[0]; 
        }
        if(index<0){
            return 0;
        }
         
        if(dp[index]!= -1){
            return dp[index];
        }
        int pick  =  arr[index] + HOUSE_robber_1(arr, dp, index-2);
        int no_pick = 0+ HOUSE_robber_1(arr, dp, index-1);

        dp[index] = Math.max(no_pick, pick);
        

        return dp[index];
    }

    
    

    
}
