public class F_insert_at_INDEX{

    
    public static class node{   //  node class 
        int data;
        node next;
     
        public  node( int data){   //  constructor 
            this.data  = data ;
    }

}


public static class linked_list{   //  class 
        node head  = null;
        node tail  = null;

    void D_insert_at_END(int val){     //  insert function under ll class 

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
                System.out.print(temp.data + "  ");
                temp  = temp.next;
        }
        System.out.println();
    }

    int size(){     ///      SIZE FUNCTION 
        int count = 0;
        node temp =  head;
        while(temp != null){
            count++;
            temp =  temp.next;
            
            }
        return count ;
    }
    void insert_at_BEGINNING( int val){    ///   BEGNINNING 
        node temp  =  new node(val);
        if(head  ==  null){
            head  = tail  = temp;
        }
        else{
            temp.next  =head;
            head  = temp;
        }

    }

    void insert_at_index(int INDEX,int val){
        node  t =  new node(val);
        node temp  = head;


        if(INDEX ==size() || INDEX>=size()){    // if we don't add this tail left behind
            D_insert_at_END(val);
            return;
        }
        else if(INDEX ==0){     //  this will at val to the head 
            insert_at_BEGINNING(val);
            return;
        }

        for(int i =1;i<=INDEX-1;i++){
            temp  = temp.next;
        }
        t.next =  temp.next; 
        temp.next  = t;

    }


}
    public static void main(String[] args) {
        System.out.println("\n\nlinked_list\n\n");

        linked_list ll =  new linked_list();
        ll.D_insert_at_END(4);    // 4
        ll.D_insert_at_END(5);   // 4 5
        ll.D_insert_at_END(6);
        ll.D_insert_at_END(12);
        ll.display();
        ll.insert_at_index(2,834);
        ll.display();
        System.out.println("tail  = " +ll.tail.data);  
        ll.display();
        ll.insert_at_index(0,117);
        ll.display();
        System.out.println();
        System.out.println();
        
        
        ll.insert_at_BEGINNING(100);
        ll.display();
        System.out.println(); 
        System.out.println(" size  = "+ ll.size());





        System.out.println("\nnew linked list\n\n");
        linked_list l1 =  new linked_list();   ///  new object in linked list class
        l1.D_insert_at_END(234);
        l1.D_insert_at_END(900);
        l1.insert_at_BEGINNING(5);
        l1.display();
        System.out.println("size = "+ l1.size());

 
 
    



    }
    
}
