import java.util.Arrays;
import java.util.Collections;
import java.util.PriorityQueue;

public class h_k_closet_element {
    static class Pair implements Comparable<Pair> {
        int diff;
        int val;

        Pair(int diff, int val) {
            this.diff = diff;
            this.val = val;
        }

        public int compareTo(Pair p) {
            return p.diff - this.diff; // remove larger diff first
        }
    }

    public static void main(String[] args) {
        System.out.println("\n k closet element\n");

        int arr[] = { 1, 2, 3, 4, 5 };
        int k = 4, x = 3;
        int[] diffArr = new int[arr.length];

        for (int i = 0; i < arr.length; i++) {
            diffArr[i] = Math.abs(arr[i] - x);
        }

        // k_closet_element(arr, diffArr, k, x);
        int[] result = k_closet_element(arr, diffArr, k, x);

        for(int num  : result){
            System.err.println(num);
        }

    }

    public static int[] k_closet_element(int arr[], int diffArr[], int k, int x) {
        PriorityQueue<Pair> pq = new PriorityQueue<>(Collections.reverseOrder());

        for (int i = 0; i < arr.length; i++) {
            pq.add(new Pair(diffArr[i], arr[i]));

            if (pq.size() > k) {
                pq.remove();
            }
        }

        int[] ans = new int[k];
        int i = 0;
        while (!pq.isEmpty()) {
            ans[i++] = pq.remove().val;
        }
        Arrays.sort(ans);
        return ans;
    }

}
