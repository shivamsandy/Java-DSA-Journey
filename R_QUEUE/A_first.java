/*


 *  Queue – Definition
    A Queue is a linear data structure that follows the FIFO principle:
    First In, First Out

    Operation	Description
enqueue()	Add element to the rear   //  add()
dequeue()	Remove element from the front   //  remove()
peek()	See the element at the front
isEmpty()	Check if the queue is empty

    REAL LIFE EXAMPLE  --Ticket line ,Print queue ,Task scheduling



 */

import java.util.LinkedList;
import java.util.Queue;

public class A_first{
    public static void main(String[] args) {
        System.out.println("\n\n THE QUEUE \n");
        
         Queue<Integer> q  =  new LinkedList<>();
         System.out.println(q.isEmpty());
         q.add(1);
         q.add(2);
         q.add(78);
         q.add(4);
         q.add(5);

         System.out.println(q);
         q.remove();
         System.out.println(q);
         q.poll();
         System.out.println(q);
         System.out.println(q.peek());
         System.out.println("size = "+q.size());
        System.out.println(q.isEmpty());
        



    }
}