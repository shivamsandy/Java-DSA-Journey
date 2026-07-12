import java.util.Scanner;

  public class x_ArrayAddition{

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

    static int[] add_arrays_using_third_array(int arr1[], int arr2[]) {  // Add two arrays element-wise
        int result[] = new int[arr1.length];
        for (int i = 0; i < arr1.length; i++) {
            result[i] = arr1[i] + arr2[i];
        }
        return result;
    }



    static void add_arrays_in_place(int arr1[], int arr2[]) {
        for (int i = 0; i < arr1.length; i++) {
            arr1[i] = arr1[i] + arr2[i];  // Update arr1 with the sum of arr1[i] + arr2[i]
        }
    }    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

    
        System.out.println("Enter the size   of the arrays1: ");
        int size = sc.nextInt();
        System.out.println("Enter the size   of the arrays2: ");
        int size2  = sc.nextInt();

        int arr1[] = new int[size];
        int arr2[] = new int[size2];

                System.out.println("Enter elements of the first array:");
        taking_input(arr1, sc);

        // Take input for the second array
        System.out.println("Enter elements of the second array:");
        taking_input(arr2, sc);

        // Add the arrays
        int result[] = add_arrays_using_third_array(arr1, arr2);

        // Print the resulting array
        System.out.println("adding array using third_array : ");
        print_array(result);

        System.out.println("inplace_array  =  ");
        add_arrays_in_place(arr1, arr2);
        print_array(arr1);
    }
}
