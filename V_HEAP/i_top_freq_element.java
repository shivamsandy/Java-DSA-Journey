
//  leetcode 347
// Input: nums = [1,1,1,2,2,3], k = 2
// Output: [1,2]

// i solved using hashmap 

import java.util.HashMap;
public class i_top_freq_element {
    public static void main(String[] args) {
        System.out.println("\n top k_ frequent element");
        int arr[] = { 1, 1, 1, 2, 2, 3, 4, 4, 4, 4, 4, 8, 9, 9, 8, 8, 9, 8, 9, 89, };
        int k = 2;
        HashMap<Integer, Integer> mp = new HashMap<>();
        for (int i = 0; i < arr.length; i++) {
            mp.put(arr[i], mp.getOrDefault(arr[i], 0) + 1);
        }
        int[] ans = new int[k];
        for (int i = 0; i < k; i++) {
            int maxFreq = -1;
            int element = -1;
            for (int key : mp.keySet()) {
                if (mp.get(key) > maxFreq) {
                    maxFreq = mp.get(key);
                    element = key;
                }
            }
            ans[i] = element;
            mp.remove(element); // remove so next max can be found
        }
        for (int y : ans) {
            System.out.println(y);
        }
    }

}
