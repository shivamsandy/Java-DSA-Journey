
//    1046. Last Stone Weight

import java.util.Collections;
import java.util.PriorityQueue;

public class b_last_stone_weight{
    public static void main(String[] args) {
        int arr[] = { 2, 7, 4, 1, 8, 1 };
        int n = arr.length;
        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());
        for (int i = 0; i < n; i++) {
            pq.add(arr[i]);
        }

        while (pq.size() > 1) {
            int x = pq.remove();
            int y = pq.remove();
            if (x > y) {
                pq.add(x - y);
            } else {
                pq.add(y - x);
            }

        }

        if (pq.size() == 0) {
            System.out.println(0);
        } else {
            System.out.println(pq.peek());
        }

    }

}
