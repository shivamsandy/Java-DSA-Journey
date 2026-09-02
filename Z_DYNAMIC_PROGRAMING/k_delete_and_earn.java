public class k_delete_and_earn {

    public static void main(String[] args) {
        int[] arr  =  {3,4,2};

        int n  =  arr.length;
        int ans[] =  new int[10*4];
        for(int i =0;i<n;i++){
            ans[arr[i]] +=arr[i]; 
        }

        for(int y  :ans){
            System.out.println(y);
        }


        int max_earn  =  Apply_pick_no_pick(ans);
        System.out.println("max earning ="+max_earn);



    }
    public static int Apply_pick_no_pick(int ans[]){
        int dp[] =  new int[10*4];
        dp[0] =     ans[0];
        dp[1] = Math.max(ans[0],ans[1]);

         for(int i=2;i<ans.length;i++){
            dp[i] = Math.max(ans[i]+ dp[i-2],dp[i-1]);
         }
        
       return dp[ans.length-1];
    }
}
