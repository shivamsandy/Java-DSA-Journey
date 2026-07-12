public class b_intersection_linked_list {    

    public static class node {  
        int data;
        node next;

        public node() {    
        }

        node(int data) {    
            this.data = data;
        }
    }

    public static class linked_list {   
        node head = null;
        node tail = null;
        int size = 0;   

        void insert_at_end(int value) {
            node temp = new node(value);
            if (head == null) {
                head = temp;
            } else {
                tail.next = temp;
            }
            tail = temp;
            size++;
        }

        void display() {
            node temp = head;
            while (temp != null) {
                System.out.print(temp.data + " "); 
                temp = temp.next;
            }
            System.out.println("\n________________________");
        }

        void insert_at_BEGINNING(int value) {
            node temp = new node(value);
            if (head == null) {
                head = temp;
                tail = temp;
            } else {
                temp.next = head;
                head = temp;
            }
            size++;
        }

        node intersection_linkedlist(node headA, node headB) {
            node tempA = headA;
            node tempB = headB;
            int lengthA = 0;
            
            while (tempA != null) {
                lengthA++;
                tempA = tempA.next;
            }

            int lengthB = 0;
            while (tempB != null) {
                lengthB++;
                tempB = tempB.next;
            }

            tempA = headA;
            tempB = headB;

            if (lengthA > lengthB) {
                int steps = lengthA - lengthB;
                for (int i = 0; i < steps; i++) {
                    tempA = tempA.next;
                }
            } else {
                int steps = lengthB - lengthA;
                for (int i = 0; i < steps; i++) {
                    tempB = tempB.next;
                }
            }

            while (tempA != tempB) {
                tempA = tempA.next;
                tempB = tempB.next;
            }

            return tempA; // Returns null if no intersection is found
        }
    }

    public static void main(String[] args) {    
        System.out.println("\n\t INTERSECTION OF TWO LINKED LIST ");
        System.out.println();   
        
        linked_list ll = new linked_list();   

        System.out.println("List 1:");
        ll.insert_at_end(4);
        ll.insert_at_end(8);
        ll.insert_at_end(16);
        ll.insert_at_end(32);
        ll.insert_at_end(64);
        ll.insert_at_end(128);
        ll.insert_at_end(256);
        ll.display();
        System.out.println("Size = " + ll.size);

        System.out.println();

        linked_list kk = new linked_list();
        System.out.println("List 2:");

        kk.insert_at_BEGINNING(9);
        kk.insert_at_end(5);

        // Creating an intersection
        kk.tail.next = ll.head.next.next.next; // Making `kk` list intersect with `ll`
        kk.tail = ll.tail; // Adjust tail to the correct position

        kk.display();
        System.out.println("Size = " + kk.size);
        System.out.println();

        node intersection = ll.intersection_linkedlist(ll.head, kk.head);
        if (intersection != null) {
            System.out.println("Intersection at node with value: " + intersection.data);
        } else {
            System.out.println("No intersection found.");
        }
    }
}
