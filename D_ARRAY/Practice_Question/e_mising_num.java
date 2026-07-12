import java.util.Scanner;

public class e_mising_num {

    // in this we have to find the missing pattern

    
    static void print_array(int arr[]){
        for(int i = 0; i < arr.length; i++){
            System.out.print(arr[i] + " ");
        }
    }

      static void taking_input(int arr[],Scanner sc){
        for(int i =0 ;i<arr.length;i++){
            arr[i] =  sc.nextInt();
        }
        System.out.println();
    }


    public static void main(String[] args) {
        System.out.println("\nfind_missing\n");

        int arr[] =  {1,2,3,4,5,6,8,9,10};



        int n  = arr.length+1;

        int expected_sum =  n*(n+1)/2;

        int actual_sum = 0;

        for(int i=0;i<arr.length;i++){
            actual_sum +=arr[i];
        }
        int misingnumber = expected_sum - actual_sum;
System.out.println("mising number is "+misingnumber);
 

        
    }
    
}  //  SCROLL DOWN 



/*
import java.util.Scanner;

public class MissingNumberInAP {

    
    static void print_array(int arr[]) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        System.out.println("\nFind the missing number in an arithmetic progression\n");

        int arr[] = {1, 3, 5, 9};  
        // Common difference  of the AP)
        int diff = arr[1] - arr[0];

        // Find the missing number
        int missingNumber = -1;
        for (int i = 0; i < arr.length - 1; i++) {
            if (arr[i + 1] - arr[i] != diff) {
                missingNumber = arr[i] + diff;
                break;
            }
        }
        if (missingNumber != -1) {
            System.out.println("The missing number is: " + missingNumber);
        } else {
            System.out.println("No missing number detected in the sequence.");
        }
    }
}
*/

