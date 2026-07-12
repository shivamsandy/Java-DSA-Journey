/*


#  REVESRE A   STACK  USING ANOTHER TWO STACK 

 #   REVERSE A STACK USING RECERSION 

*/
import java.util.Stack;

public class F_reverse {

    public static void push_bottom(Stack<Integer> s, int data){
        if(s.size() == 0){
            s.push(data);
            return ;
        }
        int top  = s.pop();
        push_bottom(s, data);
        s.push(top);
    }

    public static void reverse_recusively(Stack<Integer> st ){
        if(st.size() ==1) return;
        int top = st.pop();
        reverse_recusively(st);
        push_bottom(st, top);
    }

    public static void main(String[] args){

        System.out.println("\n\n \n");

        Stack<Integer>  st  =  new Stack<>();
        st.push(5);
        st.push(10);
        st.push(15);
        st.push(20);
        st.push(25);
        st.push(30);
        st.push(35);
        st.push(40);
        System.out.println("your stack\s");
        System.out.println(st);

        System.out.println("\nreverse using another 2 stack  ");
         //   coping in  reverse order  

         Stack<Integer> rt  =  new Stack<>();
         while(st.size()>0){
             // int x = st.peek();
             rt.push(st.pop());
             // st.pop();
         }
 
         Stack<Integer> gt  =  new Stack<>();
         System.out.println();
          
         while(rt.size()>0) {
             // int x = st.peek();
             gt.push(rt.pop());
             // st.pop();
         }
         while(gt.size()>0){
            st.push(gt.pop());;
         }

         System.out.println(st);



         System.out.println("\n reverse using recusion  :\n");
         reverse_recusively(st);
         System.out.println(st);
 
        System.out.println();

        




    }
    
}
