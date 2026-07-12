import java.util.HashMap;
import java.util.HashSet;
import java.util.PriorityQueue;

public class c_third_max {
    public static void main(String[] args) {
        System.out.println("\n  third maximum number  \n");
        int arr  []  = {3,5,2,7,35,0,86,35};
        int x  =  third_maximum(arr);
        System.out.println(x);
    

    }



    public static int third_maximum(int arr[]){
        int n = arr.length;
        PriorityQueue<Integer> pq  =  new PriorityQueue<>();
        HashSet<Integer> st  =  new HashSet<>();
        for(int i  =0;i<n;i++){
            if(st.contains(arr[i])){
                continue;
            }

            if(pq.size()<3){
                pq.add(arr[i]);
                st.add(arr[i]);
            }else {
                if(arr[i]>pq.peek()){
                    pq.remove();
                    st.add(arr[i]);
                    pq.add(arr[i]);
                }
            }
        }
        if(pq.size() !=2) return pq.peek();
        pq.poll();
        return pq.peek();

         
    }
    
}
