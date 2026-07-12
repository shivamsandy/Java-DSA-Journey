 
public class I_Linked_list_implementation {
 
    public  static class  node{
        int val;
        node next;
        node(){
 
        }
      node(int val){
          this.val  = val;
        }
 
   }
 
    public static class L_List {
   private  node head =  null;
        private int  size  = 0;

        void push(int val){
            node temp  = new node (val);
            temp.next =  head;
            head  =  temp;
            size++;
        }

        int size(){   //  return size 
            return size();
        }

        int pop(){    //  pop element  and return  that element  
            if(head  == null){
                System.out.println("stack is empty");
                return  -1;
            }
            int y  =  head.val;
            head  =  head.next;
            size--;
            return  y ;
        }

        int peek(){
            if(head  == null){
                System.out.println("stack is empty ");
                return  -1;
            }
            return head.val;
        }

        void display_rec(node h){   //  recursive display    the  linked list  in reverse order 
            if(h == null) return;
            display_rec(h.next);
            System.out.print(h.val+"   ");

        }

        void display(){  //  helper function for rec_display  
            display_rec(head);

        }

 

    }



    public static void main(String[] args) {
        
        System.out.println("    \n\n  STACK IMPLEMENTATION USING LINKED LIST  ");

        L_List  st  =  new L_List();
        st.push(1);
        st.push(2);
        st.push(3);
        st.push(4);
        st.push(5);
        st.display();
        st.pop();
        System.out.println("\n");
        
        st.display();
        System.out.println("\ntop  =   " +st.peek());
        System.out.println("\n size  =  "+st.size);

        
 
    }
    
}
