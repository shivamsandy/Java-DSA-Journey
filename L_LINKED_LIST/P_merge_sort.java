/*
 * QUESTION IS TO  sort  THE LINKED LIST  USING MERGE SORT APPROACH 
 * 
 */
public class P_merge_sort {

    public static class node {
        int data ;
        node next;
        node(){

        }
        node(int data){
            this.data  = data;
        }
    }

    public static class merge{
            node head  = null;
            node tail  =null;

            void inser_at_end(int data){
                node temp  =new node(data);

                if(head == null){
                    head =temp;
                }else{
                    tail.next= temp;
                }
                tail = temp;
        }
        void display(){      //  dsiplay function under ll class
            node temp = head ;
            while(temp != null){
                System.out.print(temp.data + "  ");
                temp  = temp.next;
            }
            System.out.println();
        }
        
        node reverse_using_pointers(){
            node current = head;
            node prev  = null;
            node agla =  null;
    
            while(current != null){
                agla = current.next;
                current.next = prev;
                prev  = current;
                current  = agla;
    
            }
            return prev;
        }
    }  

    public static void main(String args[]){
        System.out.println("\nMERGE SORT IN LINKED LIST  ");
        System.out.println();

        System.out.println();

        merge x  = new merge();
        x.inser_at_end(4);
        x.inser_at_end(1);
        x.inser_at_end(90);
        x.inser_at_end(22);
        x.inser_at_end(56);
        x.display();
         System.out.println("reverse using pointers  __ ");
        node k  = x.reverse_using_pointers();
        display(k);



        

    }
    public static void display(node head){
        node temp  = head  ;
        while(temp != null){
            System.out.print(temp.data +"  ");
            temp = temp.next;
        }
        System.out.println();
    }
    
}
