

import java.util.*;
public class r_sort_zero_one {
    static void swap(int arr[], int i,int j){   // swaping
        int temp =arr[i];
        arr[i] =arr[j];
        arr[j] =temp;
    }  

    static void sort_alternatives_two_pointer(int arr[]){
        int n = arr.length;
        int left =0,right =n-1;
        while(left<right){
            if(arr[left] ==1 && arr[right]==0){
                swap(arr, left,right);
                left++;
                right--;
            }
            if(arr[left] ==0){
                left++;
            }
            if(arr[right] ==1){
                right--;
            }
        } 
    }
    static void sort_zero_one(int []arr){  // counter approach // high__ time-complex
        int n =arr.length ;
        int count =0; 
        for(int  i=0;i<n;i++){
            //count number_of_zeros
            if(arr[i]== 0){
                count++;
            }
        }
        //0 to zeros-1 : 0 too n-1;
        for(int i=0;i<n;i++){
            if(i<count){
                arr[i] = 0;
            } else {
                arr[i] =1;
            }
        }
    }
    
    static void taking_input(int arr[], Scanner sc){  // input_an_array
        for(int i=0;i<arr.length;i++){
            arr[i] = sc.nextInt();
        }
    }

    static void print_array (int arr[]){  // print_an _array
        System.out.println("your Array ___");
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+"  ");
        }
        System.out.println();
    }
    
    public static void main(String[] args) {   // main


        System.out.println("\n\t HEADING  \n\n");

        Scanner sc = new Scanner(System.in);
        System.out.println("\n enter the size  = ");
        int size = sc.nextInt();

        
        System.out.println();

        int arr[] = new int [size];
        System.out.println("\n enter elements of array __");

        taking_input(arr, sc);

        System.out.println();
        System.out.println();
        System.out.println();        
        print_array(arr);
        
        System.out.println("sorted array__");
        sort_zero_one(arr);
        print_array(arr);

        System.out.println("\n\n\b sorted_through alternative function");
        sort_alternatives_two_pointer(arr);
        print_array(arr);
 
    
        
    }
    
}
