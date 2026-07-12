// package V_HEAP;

import java.util.PriorityQueue;

public class a_priority_queue {
    public static void main(String[] args) {
        System.out.println("\nPRIORITY QUEUE");

        System.out.println("heap  by  raghav sir  n\n");

        PriorityQueue<Integer> pq  =  new PriorityQueue<>();
        pq.add(-20);
        pq.add(1);
        pq.add(2);
        pq.add(3);
        pq.add(4);
        pq.add(5);

        System.out.println(pq.peek());
        System.out.println(pq.size());
        System.out.println(pq.remove());
        System.out.println(pq.peek());


        System.out.println(pq);

        for(int x : pq){
            System.out.println(x +" ");
        }


    }
    
}
