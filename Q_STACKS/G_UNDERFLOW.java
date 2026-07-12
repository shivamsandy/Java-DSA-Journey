/*
 * 
 *     IF STCAK IS EMPTY THEN WE CANNOT DO FURTHER POP OPERATION 
 *      IT WILL SHOW AN ERROR CALLED [ EMPTY STACK EXCEPTION ]
 */
import java.util.Stack;

public class G_UNDERFLOW {
    public static void main(String[] args) {
        System.out.println("\n\n STACK__UNDERFLOW\n");
          System.out.println("\n\n \n");

        Stack<Integer>  st  =  new Stack<>();
        st.push(5);
        st.push(10);
        st.push(15);
        st.push(20);
        st.push(40);

        System.out.println(st);  // 5 10 15 20  40
        st.pop();
        System.out.println(st); //  5 10 15 20 
        st.pop();
        System.out.println(st); //5 10 15 
        st.pop();
        System.out.println(st); //5 10 
        st.pop();
        System.out.println(st);  // 5 \\
        
        st.pop();
        System.out.println(st); //

        // st.pop();
        // System.out.println(st);
             
     
     
     
    }
    
}
