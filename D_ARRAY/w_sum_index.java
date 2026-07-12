import java.util.*;
public class w_sum_index {

    static int[] make_prefix_sum_without_extra_variable(int arr[]){
        int n = arr.length;
        for(int i=1;i<n;i++){
            arr[i] =arr[i-1] + arr[i];
    }
    return arr ;
    }
    
    static void taking_input(int arr[], Scanner sc){  // takin_input
        int n  = arr.length;
        for(int i=1;i<n;i++){
            arr[i] = sc.nextInt();
        }
    }

    static void print_array (int arr[]){  // print_array
        System.out.println("your Array ___(one based indexing)");
        int n   = arr.length;
        for(int i=1;i<n;i++){
            System.out.print(arr[i]+"  ");
        }
        System.out.println("\n");
    }
    
    public static void main(String[] args) {     // main


        System.out.println("\n\t HEADING  \n\n");

        Scanner sc = new Scanner(System.in);
        System.out.println("\n enter the size  = ");
        int size = sc.nextInt();

        int arr[] = new int [size+1];
        // System.out.println(arr.length);
        System.out.println("\n enter elements of array __");

        taking_input(arr, sc);

        System.out.println();
        
        print_array(arr);


        System.out.println();
        System.out.println("\n prefix sum without extra variable = ");
        int preofsum[] = make_prefix_sum_without_extra_variable(arr);
        print_array(preofsum);
    
        System.out.println("\n");
        System.out.println("enter your quaries __");
        int q =  sc.nextInt();

        while(q-->0){
            System.out.println("enter range __");
            int l =  sc .nextInt();
            int r =  sc.nextInt();
            int ans  =preofsum[r] -preofsum[l];
            System.out.println("sum  =  "+ans );

        }
        
    }
    
}