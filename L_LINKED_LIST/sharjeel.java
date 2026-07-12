



public class sharjeel {

   public static class node{
        int data;  // node 
        node next;  // pointer

        public node(int data){  //constructor
            this.data=data;
        }

        public node(){   //   default 

        }

    }
    static class linkedlist {
        node head =null;
        node tail=null;

        void insertion_at_end(int data){
            node temp= new node(data);
            if(head==null){
                head=temp;
                tail=temp;
            }
            else{
                tail.next=temp;
            }
            tail=temp;

        }

        void deletion(){

        }

        // int size(){

        // }
        void display(){
            node temp=head;
            while(temp !=null){

                System.out.println(temp.data);
                temp= temp.next;
            }

        }
    }
    




    public static void main(String[] args) {
        
        System.out.println("\nsharjeel");


        linkedlist x = new linkedlist();
        x.insertion_at_end(10);
        
        
        
        x.insertion_at_end(500);
        x.insertion_at_end(69);

        x.display();
    }
    
}
