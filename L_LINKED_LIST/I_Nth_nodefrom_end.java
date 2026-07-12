public class I_Nth_nodefrom_end {   // file name

    // Explanation:

    // Method 1: Nth_node
    
    // This method calculates the size of the linked list by traversing it once.
    // It then calculates the position of the nth node from the end as m = size - n + 1.
    // Finally, it traverses the list again to find the m-th node from the start.
    
    // Method 2: nthnnode2   ********************************
    
    // This is a more efficient approach that uses two pointers, fast and slow.
    // fast moves n steps ahead, then both slow and fast move one step at a time until fast reaches the end.
    // This makes slow point to the nth node from the end.

    public static node Nth_node(node head ,int n){    //  this will return a node like int , void
        
        int size  = 0;
        node temp = head ;
        while(temp != null){
            temp =  temp.next ;
            size++;
        }
        int m  =  size - n +1;
        //   mth node from strt 
        temp = head ; 
        for(int  i = 1 ;i<= m-1;i++){
            temp =  temp.next;
        }
        return temp;

    }

    public  static node nthnnode2(node head , int n ){     //  way batter code 
        node slow = head ;
        node fast = head;
        for(int i = 1 ;i<= n;i++){  ///  FIRST MOVE FAST POINTER TO  Nth POSITION   
            fast =  fast.next;
        }
        while(fast != null){
            slow =  slow.next;
            fast =  fast.next;
        }
        return slow;
    }



    

    public static class node{
        int data;
        node next;
        node(int data){
            this.data =  data ;
        }
    }


    public static void main(String[] args) {
        node a  =  new node(100);
        node b  =  new node(13);
        node c  =  new node(4);
        node d  =  new node(5);
        node e  =  new node(12);
        node f =  new node(10);
        a.next =  b ;
        b.next = c ;
        c.next =  d ;
        d.next  =  e ;
        e.next =  f ;


        node q  =  Nth_node(a,3);
        node p =  nthnnode2(c, 1);  //  node head can we change  

        System.out.println();
        System.out.println();
        System.out.println("nth node from end  : ");

        System.out.println(q.data); 

        System.out.println("eficient way  of finding node from end  :  ");
        System.out.println(p.data);   
        System.out.println();
        System.out.println();
      
    }
    
}
