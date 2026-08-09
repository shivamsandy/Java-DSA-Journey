/*      523 leetcode         */


import java.util.HashMap;

public class c_continuous_subarray {
    public static void main(String[] args) {
         int arr[] = { 23, 2, 4, 6, 7 };
        int k = 13;

        HashMap<Integer, Integer> map = new HashMap<>();
        map.put(0, -1);
        int sum = 0;
        boolean flag = false;

        for (int i = 0; i < arr.length; i++) {

            sum += arr[i];
            int rem = sum % k;
            if (map.containsKey(rem)) {

                if (i - map.get(rem) >= 2) {
                    flag = true;
                    break;
                }

            } else {
             
                map.put(rem, i);
            }

        }
        System.out.println(flag);
    }
    
}
