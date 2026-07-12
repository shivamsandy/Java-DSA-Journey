/*
  


 */


import java.util.Stack;
public class A_Implmnt_stack{
    public static void main(String[] args) {


        // int arr[] =  int[5];
        // ArrayList<Integer> arr  =  new ArrayList<>() ;
        
        System.out.println("\n\n STACK \n\n");
        
        
        Stack<Integer> st  =  new Stack<>();
        st.push(1);
        st.push(3);
        st.push(4);
        st.push(5);
        st.push(6);
        st.push(70);
          
        System.out.println("top ="+st.peek());
        System.out.println(st);
        st.pop();
        System.out.println(st);
        System.out.println("\n size is  = "+st.size());

        
        




    }


}