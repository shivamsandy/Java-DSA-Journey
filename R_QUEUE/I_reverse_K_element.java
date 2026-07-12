
/*
            reverse  k  element from the  strt of a queue


            step 1  --> deque first k  element  and ous into te stack-->  reverse  it
            step -->2 pop  all  from te stack  and enque back  add reverse  elements

            step  3-->  move te rest(n-k) element to te back   to maintain  original  order  



 */

import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;
import java.util.Stack;

public class I_reverse_K_element {
    public static void main(String[] args) {

        Scanner sc  =  new Scanner(System.in);
        

        System.out.println("\n  reverse   k element from strt  of the queue\n");


        Queue<Integer> q  =  new LinkedList<Integer>() ;
        

        q.add(10);
        q.add(20);
        q.add(30);
        q.add(40);
        q.add(50);
        System.out.println(q);

        System.out.print("k = " );
        int  k  = sc.nextInt();
        Stack<Integer> st =  new  Stack<>();


        // step 1 

        for(int i =1;  i<=k;i++){
            st.push(q.poll());
        }
        System.out.println(q);

        //  step  2

        while (st.size()!=0) {
            q.add(st.pop());
        }

        System.out.println(q);


        // step  3

        for(int i =0;i<q.size()-k;i++){
            q.add(q.remove());
        }


        System.out.println("\n first k  element  is reversed   from te strt  or te queue");

        
        System.out.println(q);




























    }
    
}
