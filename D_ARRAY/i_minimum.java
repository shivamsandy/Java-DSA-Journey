import java.util.*;
public class i_minimum{
    static int minimum(int arr[]){
        int min = arr[0];
        for(int i= 1;i<arr.length;i++){
            if(arr[i]<min){
                min = arr[i];
            }
        }
        return min;

    }



    static void print_array(int arr[]){
        System.out.println("your array  __");
        for( int i=0 ;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
    }


    static void taking_input(int arr[],Scanner sc){
        System.out.println("enter your array __");
        for(int i=0;i<arr.length;i++){
            arr[i] = sc.nextInt();
        }
    }

    public static void main(String args[]){

        System.out.println("\n\n\t MINIMUM OF ARRAY \n");
        Scanner sc = new Scanner(System.in);
        System.out.print("enter the size = ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        taking_input(arr,sc);
        print_array(arr);

        System.out.println();
        System.out.println("minimum element is___");
        // minimum(arr);
        System.out.println("minimum = "+minimum(arr));
        



    }
}