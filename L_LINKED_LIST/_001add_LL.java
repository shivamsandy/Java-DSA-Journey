public class _001add_LL {

    public static class  node {
        int val;
        node next;
        node(){

        }
        node(int val){
            this.val =val;
        }
    }
    public static class linked_list{   //  class 
            node head  = null;
            node tail  = null;

        void insert_at_end(int val){     //  insert function under ll class 

                node temp =  new node(val);
                if(head  == null){   // for empty list
                    head  = temp;
       
                }
                else{    //  for non empty list 
                    tail.next = temp;  
                }
                tail =  temp ;
        }
        void display(){      //  dsiplay function under ll class
                node temp = head ;
                while(temp != null){
                    System.out.print(temp.val + "  ");
                    temp  = temp.next;
            }
            System.out.println();
        }
        public static Node add(Node l1, Node l2) {
        Node dummy = new Node(0);
        Node curr = dummy;
        int carry = 0;

        while (l1 != null || l2 != null || carry != 0) {
            int sum = carry;

            if (l1 != null) {
                sum += l1.val;
                l1 = l1.next;
            }

            if (l2 != null) {
                sum += l2.val;
                l2 = l2.next;
            }

            carry = sum / 10;
            curr.next = new Node(sum % 10);
            curr = curr.next;
        }

        return dummy.next;
    }
    public static void printList(Node head) {
        while (head != null) {
            System.out.print(head.val + " -> ");
            head = head.next;
        }
        System.out.println("null");
    }

    }
    
        
    
    public static void main(String[] args) {
        linked_list ll =  new linked_list();
        
        ll.insert_at_end(4);    // 4
        ll.insert_at_end(5);   // 4 5
        ll.insert_at_end(6);
        ll.display();
        linked_list lp =  new linked_list();
        lp.insert_at_end(1);
        lp.insert_at_end(2);
        lp.insert_at_end(3);


         System.out.print("List 1: ");
        ll.display();

        System.out.print("List 2: ");
        lp.display();

        // Add both
        Node result = add(ll.head, lp.head);

        System.out.print("Result: ");
        printList(result);   // 7 -> 0 -> 8 -> null
        
         

        
    }

    
}
