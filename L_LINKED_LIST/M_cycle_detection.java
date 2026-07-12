/*
 *   CHECK WHEATER  THE LINKED LIST HAS  CYCLE OR NOT   
 * 
 USING SLOW AND FAST POINTER 

 */
public class M_cycle_detection {

    public  static class node {
        int data ;
        node next;
        node(){
        }
        node(int data){
            this.data =  data;
        }
    }

    public static class detecting_cycle{
        node head =  null;
        node tail  =  null;
        
        void display(){
            node temp  =  head;
            while(temp  !=null){
                System.out.print(temp.data+"  ");
                temp  = temp.next;
            }
        }
        void insert_at_BEGINNING(int value){
            node temp =  new node(value);
            if(head==null){
                head = temp;
                tail  =temp;
            }else{
                temp.next  =head ;
            }
            head  =temp;
        }
        void inser_at_end(int value){
            node temp  = new node(value);
            if(head == null){
                head =  temp;
            }
            else{
                tail.next  =temp;
            }
            tail  =temp;
        }
        
        
        boolean check_condition(){
            if(head== null) return false;
            if(head.next== null) return false;

            node slow  =head;
            node fast  =  head;
            
            while( fast !=null ){
                slow = slow.next;   
                fast  = fast.next.next;
                if(fast ==slow) return true;
            }
            return false;   
        }   
    }

    

    public static void main(String[] args) {
        System.out.println("\nDETECTING CYCLE \n\n");

        detecting_cycle x =  new detecting_cycle();
        x.inser_at_end(24);
        x.inser_at_end(18);
        x.inser_at_end(12);
        x.inser_at_end(6);
        x.display();

 

         
        System.out.print("\n it has cycle = ");
        System.out.println(" "+x.check_condition());






    }
    
}
