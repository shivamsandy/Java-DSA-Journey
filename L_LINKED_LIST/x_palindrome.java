class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}

public class x_palindrome {

    // Step 1: Deep copy
    public static Node deepCopy(Node head) {
        if (head == null) return null;

        Node copyHead = new Node(head.data);
        Node tempOriginal = head.next;
        Node tempCopy = copyHead;

        while (tempOriginal != null) {
            tempCopy.next = new Node(tempOriginal.data);
            tempCopy = tempCopy.next;
            tempOriginal = tempOriginal.next;
        }
        
 
        return copyHead;
    }

    // Step 2: Reverse a linked list
    public static Node reverse(Node head) {
        Node prev = null;
        Node curr = head;

        while (curr != null) {
            Node next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }

        return prev;
    }

    // Step 3: Compare two linked lists
    public static boolean isEqual(Node head1, Node head2) {
        while (head1 != null && head2 != null) {
            if (head1.data != head2.data) return false;
            head1 = head1.next;
            head2 = head2.next;
        }

        return head1 == null && head2 == null;
    }

    // Main function to check if it's palindrome
    public static boolean isPalindrome(Node head) {
        Node copy = deepCopy(head);
        Node reversedCopy = reverse(copy);
        return isEqual(head, reversedCopy);
    }

    // Utility to create list
    public static Node push(Node head, int data) {
        Node newNode = new Node(data);
        newNode.next = head;
        return newNode;
    }

    public static void main(String[] args) {
        Node head = null;

        // Example: List = 1 -> 2 -> 2 -> 1
        head = push(head, 1);
        head = push(head, 2);
        head = push(head, 2);
        head = push(head, 1);
        head = push(head, 1);

        if (isPalindrome(head))
            System.out.println("It's a palindrome!");
        else
            System.out.println("Not a palindrome.");
    }
}
