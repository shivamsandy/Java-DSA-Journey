// '''
// leet code 973
// '''
 
 
import java.util.Collections;
import java.util.PriorityQueue;

 

public class g_K_Closest_Points_to_Origin {
    static class triplet implements Comparable<triplet> {
        int distance;
        int x;
        int y;

        triplet(int distance, int x, int y) {
            this.distance = distance;
            this.x = x;
            this.y = y;
        }

        public int compareTo(triplet t) {
            return this.distance - t.distance;
        }

    }

    public static void main(String[] args) {
        System.out.println("\nfind the smallest distance of point from the origin \n");

        int[][] points = {
                { 1, 3 },
                { -2, 2 },
                { 5, 8 },
                { 0, 1 }
        };
        int k = 2;
        int[][] xy = K_closet(points, k);
        System.out.println("points are  \n");
        for (int[] x : xy) {
            System.out.println(x[0] + " " + x[1]);
        }
    }

    public static int[][] K_closet(int[][] points, int k) {
        PriorityQueue<triplet> pq = new PriorityQueue<>(Collections.reverseOrder()); // max heap with three input    
        for (int[] point : points) {
            int x = point[0];
            int y = point[1];
            int dic = x * x + y * y;
            pq.add(new triplet(dic, x, y));
            if (pq.size() > k) {
                pq.remove();
            }

        }
        int[][] ans = new int[k][2];
        for (int i = 0; i < k; i++) {
            triplet top = pq.remove();  
            ans[i][0] = top.x;
            ans[i][1] = top.y;

        }
        return ans;
    }

}
