public class C_deletion {
    
    public static class node{
        int data;
        node next;
        node previous;
        node(int data){
            this.data = data;
        }
    }
    public static  void display(node head){
        node temp  = head ; 
        while(temp  != null){
            System.out.print(temp.data +"  ");
            temp  = temp.next;
        }
    }
    public static  void display_reverse(node head){   //   recurssion display 
         if(head == null) return;
        node temp  = head ; 
        System.out.print(temp.data +"  ");
        display_reverse(head.previous);
    }

    public static void  display2(node random ){
        node temp =  random;
        //  move the temp  to the head 
        while(temp.previous !=null){
            temp = temp.previous;
        }
        // print the list 
        while(temp  != null){
            System.out.print(temp.data +"  ");
            temp  = temp.next;
        }
    }
    public static node insert_at_head(node head , int x){
        node t  = new node (x);
        t.next  =  head;
        head.previous  = t;
        head  = t;
        return head;
    }
    public static void insert_at_tail(node head,int data){
        node temp  = head;
        while(temp.next != null){
            temp  = temp.next;
        }
        node x  =  new node(data);
        x.next = null;
        temp.next = x;
        x.previous = temp;
    }


    public static void  inset_AT(node head ,int index ,  int data){  
        node   x  =  new node(data);

        node temp = head;

        for(int i=1 ; i<=index-1;i++){
            temp = temp.next;   
        }
        temp.next.previous = x;
         
        x.next = temp.next;
        temp.next =x; 
        x.previous =temp;
    }


    public static void delete( node head , int index){

        node temp   =   head;

        for(int i =1; i<index-1;i++){
            temp = temp.next;
        }
        temp.next =  temp.next.next;
        temp.next.next.previous = temp;

    }

    public static void main(String[] args) {
        
        System.out.println("\n\ndeletion \n\n");


        node a = new node(5);
        node b = new node(10);
        node c = new node(15);
        node d = new node(20);
        node e = new node(25);
        node f = new node(30);
        node g = new node(35);


        a.previous = null;  // head node previous pointer should be null

        a.next  = b;
        b.previous = a;
        b.next = c;
        c.previous = b;
        c.next = d;
        d.previous = c;
        d.next = e;
        e.previous = d;
        e.next = f;
        f.previous = e;
        f.next = g;
        g.previous = f;
        g.next = null;

        System.out.println(" \n\n doubly linked list  \n");
        display(a);
        System.out.println("\n  reversed list using previous node  ");
        display_reverse(g);
        System.out.println("\ndisplay whole list by passing random  node  : ___");
        display2(c);
        System.out.println();

        System.out.println("\n\nAfter insertion at head ");
        node new_head  = insert_at_head(a,0);
        display(new_head);
        
        System.out.println("\n\nAfter insertion at tail ");
        insert_at_tail(new_head, 40);
        display(new_head);


        System.out.println("\n \n insert at index \n");

        inset_AT(new_head, 2, 66);
        display(new_head);

        System.out.println("\nAFTER DELETION");

        delete(new_head, 3);
        display(new_head);

        





    }

    
}
