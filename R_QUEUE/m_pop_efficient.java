 

//    IMPLEMENT A QUEUE  USING STACK 


//   push --O(n) , peek / pop--O(1)  [  CALLED PUSH EFFICIENT ]


// u have to use 2 stack

import java.util.Stack;

public class  m_pop_efficient {

    public static class queue{
        Stack <Integer> st  =  new Stack<>();
        Stack <Integer> gt  =  new Stack<>();

        void add(int val){
           if(st.size() == 0) st.push(val);
           else{
            while(st.size()>0){
                gt.push(st.pop());
            }
            st.push(val);
           }
            while(gt.size()>0){
                st.push(gt.pop());
            }
        }
        int remove(){
            return  st.pop();
        }
        
        int  peek(){
            return  st.peek();
        }

        void display(){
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
