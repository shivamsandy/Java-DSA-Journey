

//   remove all  consecutive sequence of length grater then  or equal  to 2  
//   that contain  same element

            // ex  -- 1 2 2 3 10 10 10 4 4 4 5 7 7  2
            // output  --  1,3,5,2


import java.util.Stack;



public class M_remove_conse_sequence {



    public static int[]  remove(int[]  arr){
        int n =  arr.length;
        Stack<Integer>  st  =  new Stack<>();
        for(int i =0;i<n;i++){
            if(st.size()==0 || st.peek() !=arr[i]){
                st.push(arr[i]);
            }
            else if( st.peek()==arr[i]){
                if(i == n-1 || arr[i] !=arr[i+1]){
                    st.pop();
                }
            }
        }
        int res[]   = new int[st.size()];
        int m =  res.length;
        for(int  i =m-1;i>=0;i--){
            res[i] = st.pop();
        }

        return res;
    }


    public static void main(String[] args) {
        System.out.println(" \n\n remove consequence  \n");

        int[] arr  =  {1,2,2,3,10,10,10,4,4,4,5,7,7,2};
        int[]  res  =  remove(arr);
        

        for(int i =0 ;i<res.length;i++){
            System.out.print(res[i]+"  ");
        }


         
    }
    
}
