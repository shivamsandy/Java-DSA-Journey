 /*
  * 
  

   USER INPUT STACK  
    
   COPYING  IN SAME OR REVERSE  ORDER  using another stack  

   [ if we want to reverse the stack  
    there are  two another stack  is required ]





  */

import java.util.Scanner;
import java.util.Stack;

public class C_copy_stack {
    public static void main(String[] args) {
        System.out.println("\n\n copy stack  \n\n");
        
        Stack<Integer> st  =  new Stack<>();
        Scanner sc  =  new Scanner(System.in);

     
        System.out.println("number of  element  ");
        int n  =  sc.nextInt();
        System.out.println("enter the elmnets  : ");
        for(int i  = 1  ; i<=n; i++){
            int x   =  sc.nextInt();
            st.push(x);
        }
        System.out.println("stack  1");
        System.out.println(st);


        //   coping in  reverse order  
        Stack<Integer> rt  =  new Stack<>();
        while(st.size()>0){
            // int x = st.peek();
            rt.push(st.pop());
            // st.pop();
        }
        System.out.println("stack  2");
        System.out.println(rt);
        System.out.println(" \n\n copying in same order  \n");

        Stack<Integer> gt  =  new Stack<>();
           
        while(rt.size()>0) {
            // int x = st.peek();
            gt.push(rt.pop());
            // st.pop();
        }

        System.out.println("stack 3 : ");
        System.out.println(gt);













    }
    
}
