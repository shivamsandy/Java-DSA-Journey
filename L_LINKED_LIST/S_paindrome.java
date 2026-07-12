/*
 *  CHECK THE  LINKLIST  IS PALINDRROME OR NOT
 *
 *  STEP 1  --  DEEP COPY  LINKED LIST USING EXTRA SPACE
 *  STEP 2  ---  REVERSE THE  DUPLICATE (DEEPCOPIED ) LINKED LIST
 *  STEP3 ----  COMPARE ORIGINAL AND REVERSED LINKED LIST
 */

public class S_paindrome {

    public static class node {
        int data;
        node next;
        node(){

        }
        node(int data){
            this.data = data;
        }
    }

    public static class palindrome{
        node head  = null;
        node  tail  = null;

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

        void inser_at_beg(int data){
            node temp = new node(data);
            if (head == null){
                head = tail   =  temp;
            }else{
                temp.next = head;
                  head  = temp;
            }
        }
        node deepcopy(){
            node temp_original = head.next;
            node copy_head =  new node(head.data);
            node temp_copy = copy_head;
            while(temp_original != null){
                temp_copy.next   =  new node(temp_original.data);  // make new node 
                temp_copy =  temp_copy.next;  //  shift pointer 
                temp_original =  temp_original.next;  //  shift pointer  
            }
            return copy_head;

        }

                


    }


    public static void main(String[] args) {
        System.out.println("\n \n PALINDROME  \n");

        palindrome ff = new palindrome();
        ff.inser_at_end(1);
        ff.inser_at_end(2);
        ff.inser_at_end(3);
        ff.inser_at_end(3);
        ff.inser_at_end(2);
        ff.inser_at_end(1);

        System.out.println(" linked list  ");

        ff.display();

        
        System.out.println("\n step  1 : ");
        System.out.println("\ndeey copy done");
        node k  = ff.deepcopy();
        display(k);



        System.out.println("\n\nstep   2   :  ");
        System.out.println("\nreversed  linked list  ");
        node pre = reverse(k);
        display(pre);

        System.out.println("\n step 3  : __");
        System.out.println("\ncomparing  both original and reversed ");


        System.out.print("\n\n linked list is palindrome  : ");
        
        System.out.println(is_palindrome(ff.head, pre));






    }
    public static void display(node head ){
        node temp  =  head  ;
        while(temp  !=null){
            System.out.print(temp.data+"  ");
            temp  = temp.next;
        }
    }


    public static node reverse(node head){
        node current = head;
        node prev = null;
        node agla = null;

        while(current !=null){
            agla  =  current.next;
            current.next   =  prev;
            prev  = current;
            current = agla;
        }
        return prev;
    }
    public static boolean is_palindrome(node head1 ,  node head2){
        node temp1= head1;
        node temp2  = head2;
        while(temp1 !=null && temp2 !=null){
            if(temp1.data != temp2.data) return false;
            temp1 = temp1.next;
            temp2 = temp2.next;
        }
        return true;
    }


    
}
