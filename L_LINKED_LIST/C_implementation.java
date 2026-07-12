

public class C_implementation {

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

        void insert_at_end(int val){     //  insert function under ll class 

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

        int size(){
            int count = 0;
            node temp =  head;
            while(temp != null){
                count++;
                temp =  temp.next;
                
            }
            return count ;
        }
 
                        

        
        
        
        
        
        
    }
    public static void main(String[] args) {
        System.out.println("\n\nlinked_list\n\n");

        linked_list ll =  new linked_list();
        
        ll.insert_at_end(4);    // 4
        ll.insert_at_end(5);   // 4 5
        ll.insert_at_end(6);
        ll.display();
        System.out.println(" size  = "+ ll.size());

        ll.insert_at_end(12);
        ll.insert_at_end(7);
        ll.insert_at_end(100);
        ll.display();

        linked_list l1 =  new linked_list();   ///  new object in linked list class
        l1.insert_at_end(234);
        l1.insert_at_end(900);
        l1.display();
        System.out.println("size = "+ l1.size());

 
 
    



    }
    
}     //  file class 
