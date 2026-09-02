// GFG  check if there exists a subsequence  with sum k 

public class _00subsequence_sum_k {
    public static void main(String[] args) {
        int arr[] = {10,1,2,7,6,1,5};
        int target  = 8;
        int index =arr.length-1;

        System.out.println(recur(arr, target, index));

    }
    
    public static boolean recur(int arr[] ,int k ,int index){

        if(k==0){
            return true;
        }
        if(index ==0){
            if(k==arr[index]) return true;
            else return false;
        }

        boolean pick  = false;
        if(arr[index]<=k){
            pick = recur(arr, k-arr[index], index-1);
            if(pick) return true;
        }
        boolean no_pick = recur(arr, k, index-1);

        return pick || no_pick;

    }

}
