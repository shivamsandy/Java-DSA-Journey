/*
/*
 * Deque stands for "Double-Ended Queue" —
It is a linear data structure that allows insertion and deletion from both ends — front and rear.


 * 
 */

import java.util.Deque;
import java.util.LinkedList;

public class G_deque {
    public static void main(String[] args) {

        
        Deque<Integer> dq  =  new LinkedList<>();



        dq.addLast(1);
        dq.addLast(2);
        dq.addLast(3);
        dq.addLast(4);   //  dq.add --  adds the elemet   to  the last of queue 
        dq.addLast(5);
        System.out.println(dq);
        dq.addFirst(6);
        
        System.out.println(dq);
   
        dq.removeLast();   //  dq.remove  --  remove the first element  of the queue    
        System.out.println(dq); 
        dq.removeFirst();
        System.out.println(dq);

        System.out.println("first  = "+dq.getFirst());
        System.out.println("last = " +dq.getLast());


        System.out.println(dq);
        dq.removeAll(dq);  //  it will remove all element  of the queue
        System.out.println(dq);

   //  both add, remove behave as normal   queue

   //  there is another   function  as dq.removeFirstOccurrence(1);
   //  there is another   function  as dq.removeLastOccurrence(1);..
   
   
    }
    
}
 