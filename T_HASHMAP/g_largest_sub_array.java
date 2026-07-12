/*
     LARGEST SUB ARRAY WITH SUM 0 SUB_STRING



*/

import java.util.HashMap;

public class g_largest_sub_array {

     public static void main(String[] args) {
          System.out.println("\nLARGEST SUB ARRAY WITH SUM 0 SUB_STRING\n");

          int arr[] = {15,-2,2,-8,1,7,10};
          HashMap<Integer,Integer> mp  = new HashMap<>();

          int max_len=0;
          int pre_sum  =0;
          for(int i =0 ;i<arr.length;i++){
               mp.put(0, -1);
               pre_sum +=arr[i];
               if(!mp.containsKey(pre_sum)){
                    mp.put(pre_sum,i);
               }
               else{
                    max_len  =  Math.max(max_len, i-mp.get(pre_sum));
               }
          }

           for(int x  : arr){
               System.out.println(x);
           }

           System.out.println("max length = "+max_len);



     }
}