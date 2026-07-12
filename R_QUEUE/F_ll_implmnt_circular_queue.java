public class F_ll_implmnt_circular_queue {

   
    public static class  node{
        int val;
        node next;
        node(){

        }
        node(int val){
            this.val  = val;
        }
    }
    
    public static class  link_list_queue{
    
        node head  =  null;
        node tail = null;
        int size  = 0;

        void add(int val){
            node temp  = new node(val);
             if(head ==null){   //  if (size  == 0 )
                head = tail = temp;
             }else{
                tail.next  = temp;
                tail =temp;
                tail.next=head;
             }
             size++;
        }

        int remove(){
             if (head == null) {
                System.out.println("Queue is empty");
             }
        
            int x  =  head.val;
            head = head.next;
            tail.next=head;
            size--;
            return x;
        }


        void display(){
            node  temp  = head;
            System.out.print (temp.val+" ");
            temp=temp.next;
            while(temp!=head){
                System.out.print(temp.val+"  ");
                temp  = temp.next;
            }
            System.out.println();
        }

        int  peek(){
             if (head == null) {
                System.out.println("Queue is empty");
             }
            return  head.val;

        }
        boolean isEmpty(){
            if (size  ==0){
                return true;
            }else return  false;
        }

        
    }




    public static void main(String[] args) {
        

        System.out.println("\n circular queue linked list implementation  ");


        link_list_queue xy =  new link_list_queue();

        System.out.println(xy.isEmpty()+"\n" );
        xy.add(5);
        xy.add(80);
        xy.add(234);
        xy.add(10000);
        xy.display();   
        
        System.out.println();
        
        xy.remove(); 
        xy.display();

        xy.add(32);
        xy.add(50);
        xy.display();
        
        System.out.println("peek  = "+xy.peek());
        System.out.println("size  = "+xy.size);
        System.out.println(xy.isEmpty());





























        System.out.println();
    }
}
