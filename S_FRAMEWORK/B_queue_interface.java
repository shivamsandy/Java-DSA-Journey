// package S_FRAMEWORK;

import java.util.ArrayDeque;
import java.util.Comparator;
import java.util.Deque;
import java.util.LinkedList;
import java.util.PriorityQueue;

public class B_queue_interface {

    static void queue_example(){   //  normal  queue
        LinkedList<Integer> q  =  new LinkedList<>();
        q.offer(1);
        q.offer(2);
        q.offer(3);
        q.offer(4);
        System.out.println(q.peek()); //1
        System.out.println(q.poll()); // 2 3 4
        System.out.println(q.size());
        System.out.println(q.isEmpty());
        q.remove();
        System.out.println(q);



    }
    static void parity_queue(){
         
        PriorityQueue<Integer> pq  =  new PriorityQueue<>(Comparator.reverseOrder());   // max pq
        pq.add(10);
        pq.add(5);
        pq.add(7);
        System.out.println(pq);
        System.out.println(pq.peek());

        System.out.println(pq.poll());
        System.out.println(pq);

 


    }
    static void dequeue_example(){
        Deque<Integer> dt =  new ArrayDeque<>();
        dt.addFirst(1);   //  this are the method 
        dt.addFirst(2);
        dt.addLast(3);  //  another method   almost  similar to normal  but has some other feather
        dt.addLast(4);
        System.out.println(dt);
        System.out.println(dt.pollFirst());
        System.out.println(dt.pollLast());
        System.out.println(dt);

        
        System.out.println(dt.peek());
    }




    public static void main(String[] args) {
        System.out.println("\n queue interface ");

        // queue_example();

        // parity_queue();

        dequeue_example();


    }
    
}
