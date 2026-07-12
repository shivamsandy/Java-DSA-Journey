import java.util.Scanner;

public class p_minimum {
    static void taking_input(int arr[], Scanner sc){
        for(int i=0;i<arr.length;i++){
            arr[i] = sc.nextInt();
        }
    }

    static void print_array (int arr[]){
        System.out.println("your Array ___");
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+"  ");
        }
        System.out.println();
    }
     static int min_search(int arr[]){   //  function to find the maximum 
        int min =Integer.MAX_VALUE;   //max =lnteger.min_value;  
        for(int i=0;i<arr.length;i++){
            if(min>arr[i]){
                min = arr[i];   
            }
        }
        return min;
    }
    static int second_min(int arr[]){
        int s_min = min_search(arr);
        for(int i=0;i<arr.length;i++){
            if(arr[i] ==s_min){
                arr[i] =Integer.MAX_VALUE;
            }

        }
        int xy = min_search(arr);
        return xy;
    }
    public static void main(String[] args) {

        Scanner sc  = new Scanner (System.in);
    System.out.println("\n\nminimum ELEMENT IN ARRAY \n");  
    System.out.println();
    System.out.println("\n enter the size  = ");
        int size = sc.nextInt();

        int arr[] = new int [size];
        System.out.println("\n enter elements of array __");

        taking_input(arr, sc);

        System.out.println();
        print_array(arr);


    System.out.println("\n\nminimum = "+min_search(arr));  // calling a function
    System.out.println();
    System.out.print("second_min  = "+second_min(arr)); 

    }
    
}
