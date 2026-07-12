

/*  find th emiddile elements of linked liat in one traversal


 in case of even element of linked_list it will return right node ;
 * 
 * for  left  middle we have to just  put conditions    while(fast !=null && fast.next.next != null)
 */

// import C_implementation.linked_list;

public class k_find_middlelement {

    public static class node{
        int data;
        node next;
        node(){

        }
        node(int data){
            this.data  =  data ;
        }
    }

        static class linked_list{    //  linked list class
            node head =  null;
            node tail =  null;
            int  size  = 0 ;
            void inser_at_end(int value ){
                node temp =  new node(value);
                if(head  == null){
                    head  = temp;
                    
                }else{
                    tail.next  =  temp;
                }
                tail = temp;
                size++;
    
            }
                
            void display(){
            node temp  = head ;
            while(temp != null){
                System.out.print(temp.data + " ");
                temp = temp.next;
            }
            System.out.println();

            }

            void insert_at_BEGINNING(int value){
            node temp =  new node(value);
            if(head == null){
                inser_at_end(value);
            }else{
                temp.next  =  head ;
                head  =temp;
                size++;
            }

            }

            node middle_element(){
            node slow  = head ;
            node fast    = head  ;
            while(fast !=null && fast.next!=null){
                slow=  slow.next;
                fast  = fast.next.next;
            }
            return  slow;

        }  
            
        

    
    }
    public static void main(String[] args) {
        System.out.println(" \n\n \t finding the middle element of linked list\n\n");
         
        linked_list ll =  new linked_list();  
        ll.inser_at_end(5);
        ll.inser_at_end(10);
        ll.inser_at_end(13);
        ll.inser_at_end(26);
        ll.inser_at_end(9);
        ll.display();
        ll.insert_at_BEGINNING(50);
        ll.inser_at_end(20);
        ll.display();
        node py  =  ll.middle_element();

        System.out.print(" middle_element is  =  ");
        System.out.println(py.data);




        
    }
    
}
