// package Q_STACKS;

import java.util.Stack;
import java.util.*;

public class D_insertion {
    public static void main(String[] args) {
        Scanner  sc =  new Scanner(System.in);
        System.out.println("your stack   :   ");
        Stack<Integer>  st  =  new Stack<>();
        st.push(3);
        st.push(4);
        st.push(5);
        st.push(6);

        System.out.println(st);
        Stack<Integer> rt  =  new Stack<>();
            System.out.println("insert  at  bottom  using another stack  ");
                while(st.size()>0){
                    rt.push(st.pop());
                    
                }
                 st.push(2);
                while(rt.size()>0){
                    st.push(rt.pop());
                }

                System.out.println(st);


        System.out.println("\n insert at   any  index  ");
        System.out.println("enter index : " );

            Stack<Integer> temp  =  new Stack<>();

        int idx  =  sc.nextInt();

        while(st.size()>=idx){
             temp.push(st.pop());
        }
        st.push(sc.nextInt());
        while(temp.size()>0){
            st.push(temp.pop());
        }
        System.out.println(st);





















System.out.println();
System.out.println();
    }
     
    
}
