// package Q_STACKS;

/*
 *    
 *     DISPLAYING A STACK IN DIFFERENT WAY  
 */

import java.util.Scanner;
import java.util.Stack;

public class E_display {
   static void reverse_display(Stack<Integer> s ){ // it has same timecomplexity
        if(s.size()==0) return;
        int top  =  s.pop();
        reverse_display(s);
        System.out.print(top +"   ");
        // s.push(top);
    }
     


     public static void main(String[] args) {
        Stack<Integer> st = new Stack<>();

        Scanner sc  =  new  Scanner(System.in);
        System.out.println("\n\nyour stack \n");

        st.push(10);
        st.push(20);
        st.push(30);
        st.push(40);    
        st.push(50);
        st.push(60);
        st.push(70);
        System.out.println(st);

        System.out.println("view stack using function  ");
    Stack<Integer>  rt  =  new Stack<>();

    while(st.size()>0){
        rt.push(st.pop());
    } 
    while(rt.size()>0){
        System.out.println(rt.peek());
        st.push(rt.pop());
    }
    System.out.println(st);



    System.out.println("\ndisplaying a stack USING ARRAY  ___");

    int n =  st.size();
    int[] arr  =  new int[n];
    for(int i=n-1;i>=0;i--){
        // int x  = st.pop();
        arr[i] = st.pop();
    }
    for(int i=0;i<n;i++){

        System.out.print(arr[i] +"  ");
        st.push(arr[i]);
    }


    System.out.println("\n"+st);

    System.out.println("\n\n display recursively");

    reverse_display(st);
    System.out.println();
    System.out.println(st);


   


     


 
     }
}
