 /*
 * 
 *     implement a stack  using a queue 
 * 
 *       ** not necessary
 */
 

//    THIS IS Pop EFFICIENT CODE WHICH MEAN PUSH --o(n) ,  PEEK--O(1) ,  pop --O(1)
import java.util.LinkedList;
import java.util.Queue;
public class K_pop_efficient_implement_Stack {



    public static  class  My_stack{
        Queue<Integer> q  =  new  LinkedList<>();

        void push(int val){
             if(q.size()== 0) q.add(val);
             else{
                q.add(val);
                for(int i  =1;i<=q.size()-1;i++){
                    q.add(q.remove());
                }
             }
        }

        int peek(){
            int x  =  q.peek();
            return  x;    
        }

        int  pop(){
             return q.remove();
        }

        void display(){
            if(q.size() == 0){
                System.out.println("satck is empty  ");
            }
             System.out.println(q);
            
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
        System.out.println("peek  = "+ st.peek());
        System.out.println("pop  = "+ st.pop());
        
        st.display();

         
















    }
    
}
