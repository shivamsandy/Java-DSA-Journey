

public class  B_display{

    public static int length(node head){   // length of linked list
        int count =0;
        while(head !=null){
            count++;
            head  =  head.next;
        }
        return count;
    }


    public static void display(node head){  //     display
        node temp = head;
        while(temp  != null){
            System.out.print((temp.data+"  "));
            temp =  temp.next;
        }
        System.out.println();

    }

    public static void display_recursive(node head){   // recursively display 
        if (head == null) return ;
        display_recursive(head.next);
        // System.out.print("s");
        System.out.print((head.data +" "));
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
    
            node x  =  new node(3);  //  head node 
    
            System.out.println(x);
            System.out.println(x.data);
            System.out.println(x.next);
            
            System.out.println();
    
            node a =  new node(4);  
            node b =  new node(6);
            node c =  new node(7);
            node d =  new node(8);
            node e =  new node(9);
    
            //   5->6->7->8->9
            x.next = a;
            a.next = b;
            b.next = c;
            c.next =  d;
            d.next = e;
            System.out.println(a.data);
            System.out.println(a.next.data);
            System.out.println(a.next.next.data);
            System.out.println(a.next.next.next.data);
            System.out.println(a.next.next.next.next.data);
            // System.out.println(a.next.next.next.next.next.data);  //  error 
           



             //  display by using function 
             System.out.println("\n\n display by funcion"); 
              display(x);

              System.out.println("\n\n diplaying by recurssion \n");

              display_recursive(x);

              System.out.println();
    


              System.out.println("length = "+length(x));

              System.out.println();
              System.out.println();
              System.out.println(" \n the end ");
    
    
    
    
    
        }
        
    }
    