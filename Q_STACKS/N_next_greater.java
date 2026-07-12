   /* 

        NEXT GRETAER ELEMENT  MEANS  FIRST  ELEMENT GREATER THEN THAT 
        IF THERE IS NO GRATER ELEMENT THEN   RETURN  -1  IN THAT  PLACE  

                EX --  1 3 2 1 8 6 3 4
                OUTPUT  --- 3 8 8 8 -1 4 -1



*/
import java.util.Stack;
public class N_next_greater {
    
   
     public static void main(String[] args) {
        System.out.println("\n\n  next gretaer element ");

        
        System.out.println();
        
        
        System.out.println();
        System.out.println();

        // int [] arr  = { 1, 3,2,1,8,6,3,4};
        // int[] res = new int[arr.length];


        // for(int i=0;i<arr.length;i++){
        //     res[i] = -1;
        //     for(int j=i+1;j<arr.length;j++){
        //         if(arr[j] >arr[i]){
        //             res[i] = arr[j];
        //             break;
        //         }
        //     }
        // }
        //  System.out.print("\ninput    ");
        // for(int i=0;i<arr.length;i++){
        //     System.out.print(arr[i]+"  ");
        // }

        //  System.out.print("\noutput   ");
        // for(int i=0;i<res.length;i++){
        //     System.out.print(res[i]+"  ");
        // }
        

        
        System.out.println("\n  NEXT GREATER ELEMENTS   USING STACK \n");


        int[] arr = {4, 5, 2, 25, 23,1,15};


        for(int  y :  arr){System.out.print(y+"  ");}
        System.out.println();

        printNextGreater(arr);

     }
    



     
     public static void printNextGreater(int[]  arr){

        int  n   =  arr.length;
        int[]  ans  =  new int[n];
        Stack<Integer> st  =  new  Stack<>();

        for(int  i =  n-1;i>=0;i--){

            while(!st.isEmpty() && st.peek()<=arr[i]){
                st.pop();
            }
            if(st.isEmpty()){ 
                ans[i] = -1;
            } else{
             ans[i] =  st.peek();
            }
            st.push(arr[i]);
        }


        for(int x : ans){
            System.out.print(x+"  ");
        }




    }
}
 
