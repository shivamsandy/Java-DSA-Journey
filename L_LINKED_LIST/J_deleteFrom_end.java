public class J_deleteFrom_end { // file name


    public static node delete_from_end(node head, int n) {
        node slow = head;
        node fast = head;
       
        for (int i = 1; i <= n; i++) {
            fast  =  fast.next;

        }
        if(fast == null){
            head  =  head.next;
            return head;  // If n is greater than size of list, delete the head node and return
        }

        while(fast.next != null){
            slow  = slow.next;
            fast  =fast.next;
        }
        slow.next  =  slow.next.next;
        return head;        
    }


    public static class node {  //node class
        int data;
        node next;

        node(int data) {
            this.data = data;
        }
    }


    public static void display(node head){
        node temp = head;
        while(temp!=null){
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
        System.out.println();  // print new line after displaying list
    }

    public static void main(String[] args) {
        System.out.println();
        node a = new node(100);
        node b = new node(13);
        node c = new node(4);
        node d = new node(5);
        node e = new node(12);
        node f = new node(10);
        a.next = b;
        b.next = c;
        c.next = d;
        d.next = e;
        e.next = f;
        display(a);
        
        a  = delete_from_end(a,6);

        System.out.println();
        System.out.println(" the end  ");
        display(a);
        System.out.println();
        

    }

}
