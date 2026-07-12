import java.util.PriorityQueue;

public class f_minimum_cost_of_ropes {
    public static void main(String[] args) {
        int arr[] ={4,2,7,6,9};
        int n  = arr.length;
        PriorityQueue<Integer> pq =  new PriorityQueue<>();
        int cost =0;
        for(int i=0;i<n;i++){
            pq.add(arr[i]);
        }
        while(pq.size() > 1){
            int x =pq.poll();
            int y =pq.poll();
            int z = x+y;
            cost +=z;

            pq.add(z);
        }
        System.out.println(" minimum  cost  = " +cost);

    }
    
}
