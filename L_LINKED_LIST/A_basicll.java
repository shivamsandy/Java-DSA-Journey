

public class A_basicll {
    public static void insert_at_end(node head, int value){
        node temp  =  new node(value);
        node t =  head ;
        while(t.next !=null){
            t =  t.next ;
        }
        t.next  =  temp;

    }

    public static void display(node head){
        node temp  = head ;
        while(temp !=null){
            System.out.println(temp.data);
            temp  = temp.next;
        }
        System.out.println();
    }

    
public static class node{   // class
        int data;
        node next;  //  store the address of next node 


    public node(){   //   default 

        }
    public node(int data){   //  constructor 
        this.data = data;

    }


    }


    public static void main(String[] args) {
        System.out.println();

        System.out.println("\n\tLINKED LIST\n\n");

        node x  =  new node();  //  head node 
        x.data  =  34;

        System.out.println(x);
        System.out.println(x.data);
        System.out.println(x.next);
        
        System.out.println();

        node a =  new node(4);  //  through constructor 
        node b =  new node(6);
        node c =  new node(7);
        node d =  new node(8);
        node e =  new node(9);

        //   5->6->7->8->9  //  connecting a  node 
        x.next = a;
        a.next = b;
        b.next = c;
        c.next =  d;
        d.next = e;
        // System.out.println(a.data);
        // System.out.println(a.next.data);
        // System.out.println(a.next.next.data);
        // System.out.println(a.next.next.next.data);
        // System.out.println(a.next.next.next.next.data);
        // // System.out.println(a.next.next.next.next.next.data);  //  error 
       
        // using for loop 

        // System.out.println("\n\n using loops\n");
        // node temp = a;
        // for(int i =1 ;i<=5;i++)
        // {
        //     System.out.println(temp.data);
        //     temp =  temp.next;
        // }



        // // while (if we dont know the length  )

        // System.out.println("\n\n using while ");

        // node temp1  =x;

        // while(temp1 != null){
        //     System.out.println(temp1.data);
        //     temp1  =  temp1.next;
        // }

        display(x);
        System.out.println();

        insert_at_end(a,600);

        display(x);
 









    }
    
}
