public class D_insert_at_END{

    public static class node{   //  node class  
        int data;          
        node next;
        node(int data){ // constructor  
            this.data  =  data;

        }
    }
    public static class linked_list {
        node head  =  null;
        node tail  = null;
        
        void insert_atEnd(int val){
            node temp  = new node(val);
            if(head == null){
                head  = temp;
            }
            else{
                tail.next = temp;
            }
            tail = temp;
        }
        void display(){
            node temp = head;
            while( temp != null){
                System.out.println(temp.data);
                temp =  temp.next;
            }
        }
        
    //     void delete_from_end(int n) {
    //     node slow = head;
    //     node fast = head;
    //     for (int i = 1; i <= n; i++) {
    //         fast  =  fast.next;

    //     }
    //     if(fast == null){
    //         head  =  head.next;
    //          // If n is greater than size of list, delete the head node and return
    //     }

    //     while(fast.next != null){
    //         slow  = slow.next;
    //         fast  =fast.next;
    //     }
    //     slow.next  =  slow.next.next;
    
    // }

    }

        public static void main(String[] args) {

            System.out.println("\n\nINSERT AT END ");

            linked_list  ll2  = new linked_list();
            ll2.insert_atEnd(34);
            ll2.insert_atEnd(44);
            ll2.insert_atEnd(69);
            ll2.insert_atEnd(434);   
            ll2.insert_atEnd(80);   

              ll2.display();
            
            
            System.out.println();
            System.out.println();
            System.out.println();

            // System.out.println("removing from end : ");
            // ll2.delete_from_end(2);
            // ll2.display();





    }


    


}
