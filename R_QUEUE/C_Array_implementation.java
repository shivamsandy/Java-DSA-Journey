// package Q_UEUE;







public class C_Array_implementation {

    public static  class queue{
        int f =-1; 
        int r  =-1;
        int size  = 0;
        int arr[]   =  new int[5];

        void add(int val){
            if(r==arr.length-1){
                System.out.println("queue is full  we cannot add next element  ");
                return;
            }
            if(f==-1){
                f=r=0;
                arr[r] =val;
            }
            else{
                arr[++r] =  val;
            }
            size++;
        } 

        int remove(){ 
            if(size  == 0){
                System.out.println("queue is empty ");
            }
            int kx  =  arr[f];
            f++;
            size--;
            return kx;
        }


        void display(){
            for(int i=f;i<=r;i++){
                System.out.print(arr[i]+" "); 
            }
        }
        int peek(){
            return arr[f];
        }    

        

        boolean isEmpty(){
            if(size==0){
                return true;
            }
            else{
                return false;
            }
        }    
        




    }


    public static void main(String[] args) {
        System.out.println("ARRAY IMPLEMENT OF QUEUE ");

        queue q  =  new queue();
        q.add(1);
        q.add(2);
        q.add(3);
        q.add(4);
        q.add(5);
         
        q.display();
        System.out.println();
         
        System.out.println(q.remove());
        q.add(6);
        q.display();

        System.out.println("\nsize  =  "+q.size);

        System.out.println(q.isEmpty());

        System.out.println( "peek  =  "+q.peek());

    
       











System.out.println();

    }
    
}
