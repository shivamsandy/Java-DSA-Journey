/*
 * 
 *     implement a stack  using a queue 
 * 
 * 
 */
 

//    THIS IS PUSH EFFICIENT CODE WHICH MEAN PUSH --o(1) ,  PEEK--O(n) ,  pop --O(n)
import java.util.LinkedList;
import java.util.Queue;
public class j_Stack_using_queue  {

    public static  class  My_stack{
        Queue<Integer> q  =  new  LinkedList<>();

        void push(int val){
            q.add(val);
        }

        int peek(){
            for(int i=1;i<q.size()-1;i++){
                q.add(q.remove());
            } 
            int x =  q.peek();
            q.add(q.remove());
            return x;
        }

        int  pop(){
            if(q.size()==0){
                System.out.println("stack is empty ");
                return -1;
            }
            for(int i  =1;i<=q.size()-1;i++){
                q.add(q.remove());
            }
            int x =   q.remove();
            return  x;
        }

        void display(){
            for(int i=0;i<q.size();i++){

                int x =  q.poll();
                System.out.print(x+"  ");

                q.add(x);


            }
        }
        boolean isEmpty(){
            if(q.size()==0) return  true;
            else return false;
        }



    }


    public static void main(String[] args) {
        System.out.println("\n \n  stack using  queue  \n");     



        System.out.println("\n\n  MY STACK \n");

        My_stack st  =  new  My_stack();

        st.push(20);
        st.push(30);
        st.push(50);
        st.push(70);
        st.push(90);

        st.display();
        System.out.println();

        st.pop();
        st.display();

        System.out.println("\n"+st.isEmpty());

















    }
    
}
