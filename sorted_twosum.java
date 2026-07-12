import java.util.Arrays;

public class sorted_twosum {

    public static void main(String[] args) {
        int arr[] = {2,5,7,11,15};
        int target = 12;

        int result[] = index(arr, target);
        // System.out.println(result);
        System.out.println(Arrays.toString(result));
        

    }
    public static int[] index(int arr[],int target){
         
        int i  =0;
        int j  = arr.length-1;
        
        while (i<j){
            int current_sum  = arr[i]+arr[j];
            if(current_sum ==target){
                return new int[]{i,j};
            }else if(current_sum>target){
                j--;
            }else i++;
            
        }

             


        return new int[]{-1,-1};
    }
}