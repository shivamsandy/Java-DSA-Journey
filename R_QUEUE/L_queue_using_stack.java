
//    IMPLEMENT A QUEUE  USING STACK 


//   push --O(1) , peek / pop--O(n)  [  CALLED PUSH EFFICIENT ]

import java.util.Stack;

public class L_queue_using_stack {

    public static class queue{
        Stack <Integer> st  =  new Stack<>();
        Stack <Integer> GT  =  new Stack<>();
        void add(int val){
            st.push(val);
        }
        int remove(){
            while(st.size()>1){
                GT.push(st.pop());
            }
            int x  =  st.pop();
            while (GT.size()!=0) {
                st.push(GT.pop());
            }
            return x;
        }
        int  peek(){
              while(st.size()>1){
                GT.push(st.pop());
            }
            int x  =  st.peek();
            while (GT.size()!=0) {
                st.push(GT.pop());
            }
            return  x;
        }

        void display(){
            if(st.size()==0){
                System.out.println("queue is empty");
            }
            System.out.println(st);
        }



    }
    public static void main(String[] args) {

        queue q  =  new queue();
        q.add(1);
        q.add(2);
        q.add(3);
        q.add(4);
        q.add(7);
        q.display();
        q.remove();
        q.display();
        System.out.println("peek  = "+q.peek());

        
    }
    
}
