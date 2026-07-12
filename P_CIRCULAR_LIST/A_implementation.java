/*  
 *     THIS IS SINGLY CIRCULAR LINKED LIST  
 * 
 */

public class A_implementation {
    public static class node {
        int data;
        node next;
        node() {
        }
        node(int data) {
            this.data = data;
        }
    }
    public static class CIRCULAR {
        node head = null;
        node tail = null;


        void display(){
            System.out.print(head.data+"  ");
            node temp  =  head.next;
            while(temp !=head){
                System.out.print(temp.data+"  ");
                temp= temp.next;
            }
        }

        
         
        void insert_at_BEGINNING(int value) {
            node temp = new node(value);
            if (head == null) {
                head = temp;
                tail = temp;
            } else {
                temp.next = head;
            }
            head = temp;
        }

        void insert_at_end(int value) {
            node temp = new node(value);
            if (head == null) {
                head = temp;
                tail = temp;
            } else {
                tail.next = temp;
                tail = temp;
                tail.next =head;  //  THIS CONNECT THE TAIL BACK TO THE HEAD 
            }
        }


    }
    public static void main(String[] args) {
        
        System.out.println("\n\nsingly CIRCULAR__LIST\n");

        CIRCULAR obj  =  new CIRCULAR();
        obj.insert_at_BEGINNING(1);
        obj.insert_at_end(5);
        obj.insert_at_end(10);
        obj.insert_at_end(20);
        obj.insert_at_end(30);
        obj.insert_at_end(40);
        
        

        obj.display();


        



    }

    
}
