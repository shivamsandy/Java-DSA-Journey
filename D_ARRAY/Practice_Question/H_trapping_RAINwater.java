

/*              calculate the rain water trapped between the height of array  
 * 
 * 
 */
import java.util.Scanner;

public class H_trapping_RAINwater {
    static int RAIN_water_TRAPPING(int arr[]){
        int n  =  arr.length;
        int  left[] =  new int[n];
        int  right[] =  new int[n];

        left[0] = arr[0];
        for(int i=1;i<n;i++){
            left[i] = Math.max(left[i-1],arr[i]);
        }
        right[n-1] =  arr[n-1];
        for(int i=n-2;i>=0;i--){
            right[i] = Math.max(right[i+1], arr[i]);
        }
        int ans = 0;
        for(int i=0;i<n;i++){
            ans  += Math.min(left[i],right[i])-arr[i];
        }

        return ans;
    }
     
    static void  print_array(int arr[]){
        for(int i =0;i<arr.length;i++){
            System.out.print(arr[i]+"  ");
        }
        System.out.println();
    }

    public static void main(String[] args) { 
        System.out.println("\n\n TRAPPING RAIN WATER   PROBLEM  ");
        Scanner sc  = new Scanner(System.in);

        
         

        int  arr[] =  { 3,1,2,4,0,1,3,2};
        print_array(arr);

        System.out.println(" total rain water trapped  : ");

        System.out.println(
            RAIN_water_TRAPPING(arr));
 

        


    }
    
}
