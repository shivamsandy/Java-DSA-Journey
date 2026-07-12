public class q_duplicates_linked_list {
     public static class ListNode {
      int val;
      ListNode next;
      ListNode() {}
      ListNode(int val) { this.val = val; }

      ListNode(int val, ListNode next) { this.val = val; this.next = next; }
    }
  public static class linked_list{   //  class 
            ListNode head  = null;
            ListNode tail  = null;

        void insert_at_end(int val){     //  insert function under ll class 

                ListNode temp =  new ListNode(val);
                if(head  == null){   // for empty list
                    head  = temp;
       
                }
                else{    //  for non empty list 
                    tail.next = temp;  
                }
                tail =  temp ;
        }

        void display(){      //  dsiplay function under ll class
                ListNode temp = head ;
                while(temp != null){
                    System.out.print(temp.val + "  ");
                    temp  = temp.next;
            }
            System.out.println();
        }

        int size(){
            int count = 0;
            ListNode temp =  head;
            while(temp != null){
                count++;
                temp =  temp.next;
                
            }
            return count ;
        }
        void insert_at_beg(int val){
            ListNode temp =new ListNode(val);
            if(head==null){head =tail=temp;}
            else{
                temp.next=head;
                head=temp;
            }
        }

 
    }
    public static void main(String[] args) {
        System.out.println("\nRemove duplicates from linked list");
        linked_list list  = new linked_list();
        list.insert_at_end(1);
        list.insert_at_end(1);
        list.insert_at_end(2);
        list.insert_at_end(3);
        list.insert_at_end(3);
        list.display();
        deleteDuplicates(list.head);
        list.display();
        
    }
     public  static ListNode deleteDuplicates(ListNode head) {
        ListNode temp   = head;

        while(temp!=null && temp.next!=null){
            if(temp.val ==temp.next.val){
                temp.next=temp.next.next;
            }else{
                temp=temp.next;
            }
        }
      
        return head;
    }
    
}
