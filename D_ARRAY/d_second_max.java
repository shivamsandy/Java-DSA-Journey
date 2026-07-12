import java.util.*;

public class d_second_max {

    static int find_max(int arr[]){
        int mx =Integer.MIN_VALUE;
        for(int i=0;i<arr.length;i++){
            if(mx<arr[i]){
                mx =arr[i];
            }

        }
        return mx;
    }
    static int second_largest(int arr[]){
        int max = Integer.MIN_VALUE;
        int second_largest = Integer.MIN_VALUE;
         
        for(int i =0 ;i<arr.length ;i++){
            if(arr[i]>max){
                second_largest  =  max;
                 
                max  =  arr[i];
            }else if(arr[i] > second_largest &&  arr[i] != max){
                second_largest  =  arr[i];
            } 
            
        }
         return second_largest;
    }
    static int second_max(int arr[]){
        int max = find_max(arr);
        for(int i =0;i<arr.length;i++){
            if(arr[i] ==max){
                arr[i] =Integer.MIN_VALUE;
            }
        }
        int second_max = find_max(arr);

    return second_max;
    }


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
    public static void main(String[] args) {
        System.out.println("\n\n\t SECOND MAX \n");
        Scanner sc = new Scanner(System.in);
        System.out.println("\n enter the size  = ");
        int size = sc.nextInt();

        int arr[] = new int [size];
        System.out.println("\n enter elements of array __");

        taking_input(arr, sc);

        // System.out.println();
        // print_array(arr);
        // System.out.println("\nmax ="+find_max(arr));
        // System.out.print("\nsecond_max  = "+second_max(arr));
         

        System.out.println();
        System.out.println();
        System.out.println("  second max  =  "+second_largest(arr));
       

    }
    
}
    


    