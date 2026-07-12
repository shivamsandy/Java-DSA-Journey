public class V_reorder_List {
     public static class node {
        int data ;
        node next;
        node(){

        }
        node(int data){
            this.data  = data;
        }
        
    }
      public static class ds_ll{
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
    }
    public static void main(String[] args) {
        ds_ll x =  new ds_ll();
        x.add_at_end(1);
        x.add_at_end(2);
        x.add_at_end(3);
        x.add_at_end(4);

        
    }
    
}
