public class a_linked_list{
    public static class node{   //   node class 
        int data ;
        node next;

    public  node(){    //  default  constructor 

 
        }

        node(int data){   //  constructor 
            this.data  =  data;
        }
    }




    public static class linked_list{
        node head  =  null;
        node tail  =  null;
        int size  = 0;
        
        void insert_at_end(int value ){
            node temp  =  new node(value);  
            if(head == null){
                head  = temp;
                size++;
            }
            else{
                tail.next = temp;
                size++;
            }
            tail = temp;
        }


        void display(){
            node temp  = head;
            while(temp != null){
                System.out.print((temp.data+"  "));
                temp  =  temp.next;
            }
            System.out.println();

        }
        void insert_at_BEGINNING(int value){
            node temp =  new node(value);
            if(head == null){
                insert_at_end(value);
                return;
            }
            else{
                temp.next = head;
                head  = temp;
                size++;
            }

        }

        
    int get_at(int index){
        node temp  = head ;
        for(int i  =1;i<=index;i++){
            temp  = temp.next;
        }
        return temp.data;
    }










    }
    public static void main(String[] args) {



        System.out.println("\n\n\\ linked list \n\n");
        System.out.println();
        System.out.println();


        linked_list  ll  = new linked_list();
        ll.insert_at_end(4);
        ll.insert_at_end(8);
        ll.insert_at_end(16);
        ll.insert_at_end(32);
        ll.insert_at_BEGINNING(45);
        ll.display();
        System.out.println("size  = "+ll.size);
        ll.insert_at_BEGINNING(2);
        ll.display();
        System.out.println("size  = "+ll.size);
        System.out.println("index_data = "+ll.get_at(2));



    }
    
}
