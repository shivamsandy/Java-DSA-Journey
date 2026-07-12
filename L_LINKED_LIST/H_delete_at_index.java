public class H_delete_at_index{

    
    public static class node{   //  node class 
        int data;
        node next;
        public node(){

        }
     
        public  node( int data){   //  constructor 
            this.data  = data ;
    }

}


public static class linked_list{   //  class 
        node head  = null;
        node tail  = null;
        int size  =  0;

    void D_insert_at_END(int val){     //  insert function under ll class 

            node temp =  new node(val);
            if(head  == null){   // for empty list
                head  = temp;
   
            }
            else{    //  for non empty list 
                tail.next = temp;  
            }
            tail =  temp ;
            size++;
    }

    void display(){      //  dsiplay function under ll class
            node temp = head ;
            while(temp != null){
                System.out.print(temp.data + "  ");
                temp  = temp.next;
        }
        System.out.println();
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
        size++;
    }

    void insert_at_index(int INDEX,int val){
        node  t =  new node(val);
        node temp  = head;


        if(INDEX ==size || INDEX>=size){    // if we don't add this tail left behind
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
        size++;
 
    }


    int get_at(int index){
        node temp  = head ;
        for(int i  =1;i<=index;i++){
            temp  = temp.next;
        }
        return temp.data;
    }

    void delete_at(int index){
        if(index  == 0){ 
            head =  head.next;
            size--;
            return;
        }
        node temp  = head ;
        for(int i=1;i<=index-1;i++){
            temp  = temp.next;
        }
        temp.next  =  temp.next.next;
        tail  =  temp;
        size--;
        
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
        
        
        ll.insert_at_BEGINNING(100);
        ll.display();
        System.out.println(); 
        System.out.println(" size  = "+ ll.size);


        System.out.print("value  = ");
        System.out.println(ll.get_at(5));









        System.out.println("\nnew linked list\n\n");
        linked_list l1 =  new linked_list();   ///  new object in linked list class
        l1.D_insert_at_END(234);
        l1.D_insert_at_END(786);
        l1.D_insert_at_END(900);
        l1.insert_at_BEGINNING(5);
        l1.display();
        System.out.println("size = "+ l1.size);
        l1.delete_at(2);
        l1.display();
        System.out.println("size = "+ l1.size);
        System.out.println(l1.tail.data);    ///  error
        l1.display();
        System.out.println();
        l1.delete_at(2);
        l1.display();
        System.out.println("size  = "+ l1.size);

 
 
    



    }
    
}
