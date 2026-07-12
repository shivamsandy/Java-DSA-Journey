 /*
  * 
         implement   circular  through   array  


        ****  important question ****

  */

 

public class E_circular_queue_array_imple {

    public static  class CQA{
        int front  = -1;
        int rear  = -1;
        int size  =   0;
        int arr[]    =  new int[5];

        public void add(int val) throws Exception{
            if(size ==arr.length){  //  if queue is full
                throw new Exception("queue is full");
             }
            else if(size ==0){  //  if queue  is empty
                front  =  rear =0;
                arr[0] = val;
                
            }
            else if(rear<arr.length-1){  //  for normal  case
                arr[++rear] = val;
                
            }
            else if(rear == arr.length-1){  //  if rear reach at the end
                rear  =0;
                arr[0] = val;
                
            }
            size++;
        }  

        public int remove() throws Exception{
            if(size == 0){
                 throw new Exception("queue is empty ");
            }
            else{
                int x  =arr[front];
                if(front == arr.length-1){
                     front =0;
                     size--;
                }
                else {
                    front++ ;
                    size--;
                }
                return x;
            }
        }

        public int  peek() throws Exception{
            if(size==0){
                throw new Exception("queue is empty");
            }
            else{
                return arr[front];
            }
        }

        public void display(){
            if(size ==0){
                System.out.println("queue is empty");
            }
            else if(front<=rear){
                for(int i=front;i<=rear;i++){
                    System.out.print(arr[i]+"  ");
                }
            }
            else if(rear<front){
                for(int i= front;i<=arr.length-1;i++){
                    System.out.print(arr[i]+"  ");
                }
                 for(int i=0;i<=rear;i++){
                    System.out.print(arr[i]+"  ");
                }
            }
            System.out.println();

        }

        public boolean isEmpty(){
            if(size ==0){
                return true;
            }else{
                return false;
            }
        }




    }

    public static void main(String[] args) throws Exception {


        System.out.println("\n implement circular queue through array  \n");

        
    CQA  q  =  new CQA();
    q.display();
    q.add(1);
    q.add(2);
    q.add(3);
    q.add(4);
    q.add(5);
    q.display();
    q.remove();
    q.display();
    q.add(7);
    q.display();

    
    q.add(8);





    }
    
}
