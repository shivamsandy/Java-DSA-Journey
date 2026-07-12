import java.util.Scanner;

public class y_ArrayAdditionWithReverse {

    static void taking_input(int arr[], Scanner sc) {  // Input array elements
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }
    }

    static void print_array(int arr[]) {  // Print array elements
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    static void add_arrays_with_reverse(int arr1[], int arr2[]) {  // Add arr2 in reverse to arr1
        int n = arr1.length;
        for (int i = 0; i < n; i++) {
            arr1[i] = arr1[i] + arr2[n - 1 - i];  // Add arr2 elements in reverse
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
 

        System.out.println("\n\n size of the arrays: ");
        int size = sc.nextInt();

        
        int arr1[] = new int[size];
        int arr2[] = new int[size];
        System.out.println();
        


        
        System.out.println("Enter elements of the first array:");
        taking_input(arr1, sc);


        System.out.println("Enter elements of the second array:");
        taking_input(arr2, sc);

        
        add_arrays_with_reverse(arr1, arr2);

        
        System.out.println("The result of the addition (with the second array added in reverse) is:");
        print_array(arr1);
        

        
    }
}
