/*2461. Maximum Sum of Distinct Subarrays With Length K */

import java.util.HashMap;
import java.util.HashSet;

public class b_max_sum_distinct_subarray {

    public static void main(String[] args) {
        System.out.println("\nMaximum Sum of Distinct Subarrays With Length K\t");

        int arr[] = {1,5,4,2,9,9,9};
        int  k = 3;
        HashMap<Integer,Integer> map  =  new HashMap<>();

        int sum  =0 ; 
        int max  =0 ; 
        for(int i=0;i<arr.length;i++){
            sum +=arr[i];
            map.put(arr[i], map.getOrDefault(arr[i], 0) + 1);

            if(i>=k){
                sum -= arr[i-k];
                map.put(arr[i-k],map.get(arr[i-k])-1);

                if(map.get(arr[i-k]) == 0){
                    map.remove(arr[i-k]);
                }

            }

            if(i>=k-1 && map.size() ==k){
                max  =  Math.max(sum, max);
            }
        }
         





    }   
}
