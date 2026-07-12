/*
 * BEST  BUBBLE SORT 
 * 
 * best case time complexity   :  O(n2)
 * 
 * space complexity  :  O(1)
 * 
 * in optimised  case  O(n);
 */


import java.util.Scanner;


public class B_bubble_sort {

    static void taking_input(int arr[] ,Scanner sc){

        System.out.println("enter elements : ");
        for(int i =0 ;i<arr.length;i++){
            arr[i] = sc.nextInt();
        }

    }
    static void printing_arr(int arr[] ){
        System.out.println("your array :  ");
        for(int i =0 ;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }

    // Time complexity: O(n^2) worst/average case, O(n) best case when array is already sorted
    static int bubble_sort(int arr[], int n) {
        int total_swaps = 0;
        int passes = 0;
        
        for(int i = 0; i < n-1; i++) {  // O(n) passes
            boolean swapped = false;
            for(int j = 0; j < n-i-1; j++) {  // O(n) comparisons per pass
                if(arr[j] > arr[j+1]) {
                    // Swap elements
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                    
                    total_swaps++;
                    swapped = true;
                }
            }
            passes++;
            
            // Array is sorted if no swaps occurred
            if(!swapped) {
                printing_arr(arr); 
                System.out.print("\n\nPasses needed for sorting: " + passes);
                System.out.print("\n\nTotal swaps: ");
                return total_swaps;
            }
        }

        System.out.println("Sorted array:");
        printing_arr(arr);
        System.out.print("Total swaps: " + total_swaps);
        System.out.print("\nPasses needed for sorting: " + passes);    // small error
        return total_swaps;
    }


    public static void main(String[] args) {
        System.out.println("\n\n bubble sort \n");
        Scanner sc  =new Scanner(System.in);
        

        System.out.print("size  = ");
        int size  = sc.nextInt();
        int arr[] = new int [size];

        taking_input(arr ,sc);

        // printing_arr(arr);

        System.out.println(bubble_sort(arr, size));
         


    }
    
}
