 /*
 *  FIND OUT THE NODE WHERE THE CYCLE BEGINS , 
 *      THE NODE AT WHICH TAIL POINTS
 * 
 */

public class N_nodecycle{

    public static class node {
        int data;
        node next;
        node() {
        }
        node(int data) {
            this.data = data;
        }
    }

    public static class detecting_cycle {
        node head = null;
        node tail = null;

        void display() {
            node temp = head;
            System.out.println();
        
            while (temp != null) {
                System.out.print(temp.data + "  ");
                temp = temp.next;
            
            }
            System.out.println("...");
        }
        node find_cycle(){

            node slow =head;
            node fast =head;
            while(fast!=null){
                slow = slow.next;
                fast=fast.next.next;
                if(fast == slow)  break;
            }
            node temp = head;
            while(temp!=slow){
                temp=temp.next;
                slow= slow.next;
            }
            return slow;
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
            }
        }

        // Function to create a cycle at a given position
        void createCycle(int pos) {
            if (head == null || pos < 1) return;
            
            node temp = head;
            node cycleNode = null;
            int count = 1;

            // Traverse to find the node at position 'pos'
            while (temp != null) {
                if (count == pos) {
                    cycleNode = temp; // Node where cycle should start
                }
                if (temp.next == null) {  
                    temp.next = cycleNode; // Creating the cycle
                    break;
                }
                temp = temp.next;
                count++;
            }
        }

        boolean check_condition() {
            if (head == null || head.next == null) return false;

            node slow = head;
            node fast = head;
            while (fast != null && fast.next != null) {
                slow = slow.next;
                fast = fast.next.next;
                if (fast == slow) return true;
            }
            return false;
        }
    }

    public static void main(String[] args) {
        detecting_cycle x = new detecting_cycle();
        x.insert_at_end(24);
        x.insert_at_end(18);
        x.insert_at_end(12);
        x.insert_at_end(75);
        x.insert_at_end(10);
        x.insert_at_end(88);
        x.insert_at_end(66);
        x.display();

        x.createCycle(2); // Creates a cycle at position 2 (node with value 18)
       
        // x.display();   // display function goes into infinite loop  
        node q  =  x.find_cycle();
        System.out.println("\n");

        System.out.print("node at which cycle strts : ");
        System.out.print(q.data);
        System.out.println("\nCycle detected: " + x.check_condition());
    }
}
