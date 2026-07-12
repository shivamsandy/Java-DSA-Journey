/* 
           METHOD   2   of checking palindrome  
            

           step  1  ---   find middle using  two pointer approach 
           step  2  ---  reverse a list  after the  middle  
           step  3  ---  compare both the linked list  

*/

public  class S_q_palindrome {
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
    
   

    boolean is_palindrome(){
        node slow  =  head;
        node fast  =  head;
        while(fast.next!=null && fast.next.next !=null){  //  condition for finding middle 
            slow  =  slow.next;
            fast  =  fast.next.next;
        }

        node temp  = reverse_using_pointers(slow.next);
        slow.next= temp;  //  connecting the reversed part with slow pointers

        node p1  =head;
        node p2  = slow.next;
        while(p2 !=null){
            if(p1.data != p2.data) return false;
            p1 = p1.next;
            p2 =  p2.next;

        }
        return true;
    }



}
    public static void main(String[] args){


        System.out.println(" \n\n\t METHOD 2  ");

        
        palindrome ff = new palindrome();
        ff.inser_at_end(1);
        ff.inser_at_end(2);
        ff.inser_at_end(3);
        ff.inser_at_end(3);
        ff.inser_at_end(2);
        ff.inser_at_end(1);
        ff.display();

        System.out.println("linked list is palindrome   : "+ff.is_palindrome());

    }
    public  static node reverse_using_pointers(node head){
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
