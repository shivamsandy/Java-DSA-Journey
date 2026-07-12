/*
 * question is to sort two sorted array using extra variable 
 * 
 * 
 *  list  provided to the function must be sorted  
 * (you can use merge sort to sort list )
 */

public class O_merge_linked_list {

    public static class node{
        int data;
        node next;
        node(){

        }
        node(int data){
            this.data  =  data;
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

        node  merge_two_sorted_extra_space(node list1,node list2){
            node temp1 = list1;
            node temp2  = list2;
            node head  =  new node(100);
            node temp  =head;

            while (temp1!=null && temp2 !=null){
                if(temp1.data < temp2.data){   
                    node a =  new node(temp1.data);
                    temp.next = a;
                    temp  =a;
                    temp1 = temp1.next;
                }
                else{
                    node a =  new node(temp2.data);
                    temp.next = a;
                    temp  =a;
                    temp2 = temp2.next;

                }

            }
            if(temp1 ==null){
                temp.next =temp2;
            }else{
                temp.next = temp1;

            }
            return head.next;
        }


        node merge_two_sorted_without_extra_space(node list1 ,node list2){
            node t1 = list1;
            node t2  = list2;
            node   h  =  new node(4);
            node t  =  h;
            while(t1 !=null && t2 !=null){
                if(t1.data <t2.data){
                    t.next =t1;
                    t=t1;
                    t1=t1.next;
                }else{
                    t.next =t2;
                    t =t2;
                    t2 =t2.next;
                }
            }
            if(t1 ==null){
                t.next =t2;
            }else{
                t.next =t1;
            }
            return h.next;
        }
    }

    public static void main(String[] args) {
        System.out.println("\nlist must be in sorted order ___\n" );
        System.out.println("\n\nlinked list 1 : ");

        linked_list ll =  new linked_list();

        ll.D_insert_at_END(2);    // 4
        ll.D_insert_at_END(5);   // 4 5
        ll.D_insert_at_END(6);
        ll.D_insert_at_END(12);
        ll.display();

        System.out.println("linked list   2  :  ");
        
        linked_list xy = new linked_list();
        xy.D_insert_at_END(22);
        xy.D_insert_at_END(33);
        xy.D_insert_at_END(44);
        xy.D_insert_at_END(55);
        xy.D_insert_at_END(66);
        xy.display();

        System.out.println("\n merged   list");

        node q = ll.merge_two_sorted_extra_space(ll.head,xy.head);
        display(q);

        System.out.println("without extra space ");

        node p  = xy.merge_two_sorted_without_extra_space(xy.head,ll.head);
        display(p);
       
    
        
    }
    public static void display(node head){      //  dsiplay function under ll class
        node temp = head ;
        while(temp != null){
            System.out.print(temp.data + "  ");
            temp  = temp.next;
        }


        System.out.println();
        System.out.println();
        System.out.println();
        System.out.println();
        System.out.println();
        System.out.println();
        System.out.println();
               
    }
}
