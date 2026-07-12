


import java.util.*;
public class v_prefix_sum {
    
    static int[] make_prefix_sum_without_extra_variable(int arr[]){
        int n = arr.length;
        for(int i=1;i<n;i++){
            arr[i] =arr[i-1] + arr[i];
    }
    return arr ;
    }
    static int[] make_prefix_sum_with_extra_variable(int arr[]){
        int n = arr.length;
        int pref[] =new int [n];
        pref[0] =arr[0];
        for(int i=1;i<n;i++){
            pref[i] =pref[i-1] +  arr[i];
    }
    return pref ;
    }
    
    static void taking_input(int arr[], Scanner sc){  // takin_input
        for(int i=0;i<arr.length;i++){
            arr[i] = sc.nextInt();
        }
    }

    static void print_array (int arr[]){  // print_array
        System.out.println("your Array ___");
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+"  ");
        }
        System.out.println("\n");
    }
    
    public static void main(String[] args) {     // main


        System.out.println("\n\t HEADING  \n\n");

        Scanner sc = new Scanner(System.in);
        System.out.println("\n enter the size  = ");
        int size = sc.nextInt();

        int arr[] = new int [size];
        System.out.println("\n enter elements of array __");

        taking_input(arr, sc);

        System.out.println();
        
        print_array(arr);

        int pref[]= make_prefix_sum_with_extra_variable(arr);
        System.out.println("\nmake prefix sum with extra variable  =  ");
        print_array(pref);


        System.out.println("\n\n");


        int crr[]= make_prefix_sum_without_extra_variable(arr);
        System.out.println("prefix sum without extra variable = ");
        print_array(arr);
        System.out.println();
        


        
    } 
    
}