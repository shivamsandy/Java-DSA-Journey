/*
 * 
 * 
 * 
 *       two sum  problem  
 *  means  targeted sum  of two values  
 */

public class sts {

    public static void main(String[] args) {
        System.out.println("\n two sum  problem ");

        int[]  arr =  {3,3};
        int target  =  6;
         
        int[] ans = new int[2];
        

        for(int i  =0;i<arr.length;i++){

            for(int j=i+1;j<arr.length;j++){
                if(arr[i]+arr[j]==target){
                    ans[0] =i;
                    ans[1] =j;
                    break;
                }
            }

        }

        //  u can also paste the code on leet code  
        // QUESTION  NO 1  
        

        for(int i:ans){
            System.out.println(i);
        }
         

    }
}