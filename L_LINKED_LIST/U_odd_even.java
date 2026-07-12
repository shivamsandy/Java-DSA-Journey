/*  Question  ---

 *        REARRANGE  the odd indices first and  even indices after that
 *           without changing their order 
 *
 *     first node is considered as odd 
 */
public class U_odd_even {
    public static class node {
        int data ;
        node next;
        node(){

        }
        node(int data){
            this.data  = data;
        }
        
    }
    public static class Odd_Even{
        node head  =  null;
        node tail  = null;

        void add_at_end(int data){
            node temp =  new node(data);
            if(head==  null){
                head = temp;
            }else{
                tail.next  = temp ;
            }
            tail  = temp;
        }

        void display(){
            node temp  =  head;
            while(temp !=null){
                System.out.print(temp.data+"   ");
                temp  =  temp.next;
            }
        }
        node Odd_Even(){
            node odd  = new node(0);
            node even  =  new node(0);
            node temp_O  =  odd;
            node temp_E  =  even;
            node temp  = head  ;
            while(temp != null){
                temp_O.next  = temp;
                temp  =  temp.next ;
                temp_O = temp_O.next;

                temp_E.next  = temp;
                if(temp == null){
                    break;
                }
                temp  =  temp.next ;
                temp_E = temp_E.next;
            }
            odd =  odd.next;
            even =  even.next;
            temp_O.next  = even;
            return odd; 
        }


    }


    public static void main(String[] args) {

        Odd_Even num  =  new Odd_Even();
        System.out.println("\n\n L_list  \n");
        num.add_at_end(3);
        num.add_at_end(7);
        num.add_at_end(9);
        num.add_at_end(80);
        num.add_at_end(4);
        num.add_at_end(12);
        num.add_at_end(6);
        num.add_at_end(100);
        num.add_at_end(5);

        
        num.display();
        num.Odd_Even();
        System.out.println("\n\n L_list \n");
        num.display();
        System.out.println();

    

        
    }
    
}
