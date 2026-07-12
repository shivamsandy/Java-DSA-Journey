


// ⭐ What is a K-Sorted Array ?
// A K-sorted (Nearly Sorted) array means:
// 👉 Every element in the array is at most k positions away from its correct sorted position.



import java.util.PriorityQueue;
public class e_k_sorted_array {
    public static void main(String[] args) {
        System.out.println("k_sorted array  \n");
        int arr[]   =  {6,5,3,2,8,10,9};

        k_sorted(arr,3);

        for( int y  :arr){
            System.out.println(y);
        }
    }
    
    public static int[] k_sorted(int arr[],int k){
        int n  =  arr.length;
        int idx  =0;
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        for(int i =0;i<n;i++){
            pq.add(arr[i]);
            if(pq.size()>k){
                 arr[idx++] =pq.remove();
            }
        }
        while(pq.size()>0) arr[idx++] =pq.remove();
        return arr;
    }
}
