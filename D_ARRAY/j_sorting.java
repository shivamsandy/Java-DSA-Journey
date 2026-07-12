
import java.util.*;
public class j_sorting {
    public static void main(String[] args) {
        System.out.println("\n\n\t ARRAY_SORTING\n\n");
        System.out.println();

        int[] arr = new int[5];
        Scanner sc =new Scanner(System.in);
        System.out.println("enter your array :");


        for(int i=0;i<arr.length;i++){  // input
            arr[i] =sc.nextInt();
            
        }
        


        System.out.println(" your array_");  // print an_array
        for(int x : arr){
            System.out.println(x);
        }


        Arrays.sort(arr);                  //  function for sorting
        System.out.println("sorted array_");
        for(int x : arr){
            System.out.println(x);
        }
        System.out.println();
        
    }
    
}
