/* 


         array  implementation using stack   

*/
 

public class H_Array_implementation {

    public static class Stack{
        private int[]  arr = new int[5];
        private  int idx  =  0;
         
        void push(int x) {
            if(Isfull()){
                System.out.println("stack  is full ");
                return ;
            }
            arr[idx] = x;
            idx++;
        }
        int peek(){
            if(idx == 0){
                System.out.println("stack is empty ");
                return 0;
            }
            return  arr[idx-1];
        }

        int pop(){
            if(idx  ==  0 ) {
                 System.out.println("  STACK IS EMPTY");
                 return -1;
            }

            int top  =  arr[idx-1];
            arr[idx-1] = 0;
            idx--;
            System.out.println();
            return top;
        }

        void display(){
            if(idx==0){
                System.out.println("stack is empty ");
            }
            for(int i =0 ; i<=idx-1;i++){
                System.out.print(arr[i]+"   ");
            }
        }
        int size(){
            System.out.print("size  = ");
            return idx;
        }
        boolean Isempty(){
            if(idx==  0){
                return  true;
            }else  return  false;
        }
        boolean Isfull(){
            if(idx  == arr.length)  return true;
            else return false ;
           }
        int  capacity(){
                return arr.length;
             }

    }


    public static void main(String[] args) {
        System.out.println("\n\n  ARRAY implementation using stack  \n");
        Stack st  =  new Stack();  //  this is object   in class name called stack  

        st.push(1);
        st.push(2);
        st.push(3);
        st.push(4);
        st.push(5);
        st.display();
         
        System.out.println(st.pop());
        System.out.println("\n");
        
        st.display();

        System.out.println();

        System.out.println( st.size());
        
        // System.out.println(st.Isempty());

        
        System.out.println(st.peek());

        st.push(20);
        System.out.println(st.Isfull());
        st.display(); 

        System.out.println(st.pop());
        st.display();
        

       




    }
    
}
