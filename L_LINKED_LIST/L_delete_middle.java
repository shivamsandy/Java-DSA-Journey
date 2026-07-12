/*deleting   middle elemnet in the linked list  
 * 
 * there  is linked list of two length   odd and even 
 *  in case off odd  we just have to reach node before  the middle element to be deleted  
 * 
 *  in case off even tere is two midddle  we have to delete here  the right one  
 * 
 */


public class L_delete_middle {

    public static class node{   //   creating a node classs  
        int data;
        node next;
        // node(){

        // }
        node (int data){
            this.data = data;
        }
    }
    static class linked_list{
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
            node temp   =  new node (value);
            if(head == null){
                head  =temp;
                tail  = temp;
            }
            else{
                tail.next  = temp;    
            }
            tail  = temp;
        }

        void  delete_middle(){
            if (head == null || head.next == null) {
                System.out.println("\nList is too short to delete the middle element.");
                return;
            }


            node slow =  head;
            node fast =  head;

            while(fast.next.next !=null && fast.next.next.next !=null  ){
                slow = slow.next;
                fast   =  fast.next.next;
            }
            slow.next = slow.next.next;
        }


    }

    public static void main(String[] args) {
        System.out.println("\nDeleting middle element  of a linked list \n\n");

        linked_list xy =  new linked_list();
        xy.inser_at_end(6);
        xy.inser_at_end(7);
        xy.inser_at_end(8);
        xy.inser_at_end(9);
        xy.inser_at_end(10);
        System.out.println();
        xy.inser_at_end(600);

        xy.display();
        xy.delete_middle();


        System.out.println("\n after deleting middle \n ");
        xy.display();





    }
    
}
