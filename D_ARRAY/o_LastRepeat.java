import java.util.Scanner;

public class o_LastRepeat {
    static int last_repeat(int arr[]){
        int n = arr.length;
        for(int i = n-1; i >= 0; i--){ // Start from the last element
            for(int j = i-1; j >= 0; j--){
                if(arr[i] == arr[j]){
                    return arr[i]; // Return the first repeating element (from the end)
                }
            }
        }
        return -1; // Return -1 if no repeating element is found
    }
    
    static void taking_input(int arr[], Scanner sc){
        for(int i = 0; i < arr.length; i++){
            arr[i] = sc.nextInt();
        }
    }

    static void print_array(int arr[]){
        for(int i = 0; i < arr.length; i++){
            System.out.print(arr[i] + " ");
        }
    }
    
    public static void main(String[] args) {
        System.out.println("\nFind the last repeating element in the array\n");

        Scanner sc = new Scanner(System.in);
        int size;
        System.out.println("Enter the size of the array: ");
        size = sc.nextInt();

        int arr[] = new int[size];

        System.out.println("Enter the elements of the array: ");
        for(int i = 0; i < arr.length; i++){   // Input elements into the array
            arr[i] = sc.nextInt();
        }

        System.out.println("Your array: ");
        print_array(arr);  // Print the array
        System.out.println();

        int lastRepeatingElement = last_repeat(arr);
        if(lastRepeatingElement != -1){
            System.out.println("\nThe last repeating number = " + lastRepeatingElement);
        } else {
            System.out.println("\nNo repeating numbers found.");
        }
    }
}
