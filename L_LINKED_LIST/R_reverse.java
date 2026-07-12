/*
 *    REVERSE A LINKLIST   
 */

public class R_reverse {

    public static class node {
        int val;
        node next ;
        node(){

        }
        node(int val){
            this.val = val;
        }
        
    }
    public static node reverse(node head){
        if(head.next  == null) return head;

        node new_head = reverse(head.next);
        head.next.next =head;
        head.next  =null;
        return new_head;
    }

    public static node reverse_using_pointers(node head){
        node current = head;
        node prev  = null;
        node agla =  null;

        while(current != null){
            agla = current.next;
            current.next = prev;
            prev  = current;
            current  = agla;

        }
        return prev;
    }
    public static void display( node head){
        if(head==null){
            System.out.println();
            return;
        }

        System.out.print(head.val+" ");
        display(head.next);

    }



    public static void main(String[] args) {
        
        node a  =  new node(3);
        node b  =  new node(4);
        node c  =  new node(5);
        node d  =  new node(6);
        node e  =  new node(56);

        System.out.println("\n\n");
        a.next =b;
        b.next = c;
        c.next  =d;
        d.next  = e;
        e.next =null;

        System.out.println("original LL");
        display(a);
         System.out.println();

        System.out.println("reversed recurcively ___-");
        a = reverse(a);

        display(a);

        System.out.println("reversed using  pointers  : ");

        a = reverse_using_pointers(a);
        display(a);  // we can also using  a new node to display 
        System.out.println();




    }
    
}
 