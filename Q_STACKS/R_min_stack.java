/*

   "Implement a stack that supports push, pop, top, and
    retrieving the minimum element in constant time without using extra space"




*/
import java.util.Stack;

public class R_min_stack {
    Stack<Integer> st  =  new Stack<>();

    int minimum =-1;
    void push(int val){
        if(st.size()==0){
            st.push(val);
            minimum =  val;
        }
        else if(val>=minimum){
            st.push(val);
        }
        else if(val<minimum){
            st.push(2*val-minimum);
            minimum =val; 
        }
    }

    void pop(){
        if(st.size()==0) return ;
        else if(st.peek()>=minimum){
            st.pop();
        }
        else if(st.peek()<minimum){  // fake value padi hai
            int old_min  =  2*minimum - st.peek();
            minimum = old_min;
            st.pop();
        }
    }

    int top() {
        if (st.isEmpty()) return -1;

        int top = st.peek();
        if (top >= minimum) return top;
        else return minimum;  // it's encoded
    }

    int get_min(){
        return minimum;
    }
    void display(){
        System.out.println("\nyour stack");
         while(st.size()!=0){
            System.out.println(st.peek());
            st.pop();
         }
    }
    public static void main(String[] args) {
        System.out.println("\n MIN STACK  WITHOUT USING EXTRA VARIABLE  : ");

        R_min_stack xy  =  new R_min_stack();
        xy.push(7);
        xy.push(8);
        xy.push(5);
        xy.push(6);
        xy.push(3);
        xy.push(4);
         

        System.out.print("minimum  =  ");
         System.out.println(xy.get_min());
         System.out.println("top = "+xy.top());

         System.out.println();
         
         xy.pop();
         System.out.print("minimum  =  ");
         System.out.println(xy.get_min());
         System.out.println("top = "+xy.top());
         
         System.out.println();
         
         xy.pop();
         System.out.print("minimum  =  ");
         System.out.println(xy.get_min());
         System.out.println("top = "+xy.top());

        // System.out.print("top  = ");
        // System.out.println(xy.top());



       






    }
    
}
