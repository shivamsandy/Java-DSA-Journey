

/*

                REVERSE A QUEUE


            --->  reverse a  queue using   SATCK
            ---> revrese a queue using  recursion


                 



 */

import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;




public class H_reverse_queue {

    static  void reverse_queue_recursion(Queue<Integer>  q){
        if(q.isEmpty()) return;
        int front  =  q.poll();
        reverse_queue_recursion(q);
        q.add(front);

    }

    public static void main(String[] args) {
        

        System.out.println("\n\nreverse  queue  ");

        Stack<Integer>  st  =  new  Stack<>();
        Queue<Integer> q =  new LinkedList();

        q.add(1);
        q.add(2);
        q.add(3);
        q.add(4);
        q.add(5);
        System.out.println(q);


        while(q.size()!=0){
            st.push(q.remove());
        }

        while(st.size() !=0){
            q.add(st.pop());
        }



        System.out.println("\nreverse using stack ");
        System.out.println(q);


        System.out.println();
        System.out.println("\nreverse using  recursion ");
         
        reverse_queue_recursion(q);
        System.out.println(q);








    }
}