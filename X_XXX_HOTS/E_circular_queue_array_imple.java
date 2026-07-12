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
        int arr[]    =  new int[8];

        public void add(int val) throws Exception{
            if(size ==arr.length){  //  if queue is full
                throw new Exception("queue is full");
            }
            else if(size ==0){  //  if queue  is empty
                front  =  rear =0;
                arr[rear] = val;
            }
            else if(rear<arr.length-1){  //  for normal  case
                arr[++rear] = val;
            }
            else if(rear == arr.length-1){  //  if rear reach at the end
                rear  =0;
                arr[0] = val;
            }
        }  

        public int remove() throws Exception{
            if(size == 0){
                 throw new Exception("queue is empty ");
            }
            else{
                int x  =arr[front];
                if(front == arr.length-1) front =0;
                else front++;
                return x;
            }
        }

        public int  peek() throws Exception{
            if(size==0){
                throw new Exception("queue is empty");
            }
            else{
                return arr[rear];
            }
        }
        public void display(){
            if(size ==0){
                System.out.println("queue is empty");
            }
            if(front<=rear){
                for(int i=front;i<=rear;i++){
                    System.out.print(arr[front]+"  ");
                }
            }
            else if(rear<=front){
                for(int i= front;i<arr.length-1;i++){
                    System.out.print(arr[front]+"  ");
                }
                 for(int i=0;i<=rear;i++){
                    System.out.print(arr[i]+"  ");
                }
            }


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





    }
    
}
