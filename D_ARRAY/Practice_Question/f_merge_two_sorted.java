import java.util.*;

public class f_merge_two_sorted {

      static void print_array(int arr[]){
        for(int i = 0; i < arr.length; i++){
            System.out.print(arr[i] + " ");
        }
    }

      static void taking_input(int arr[],Scanner sc){
        for(int i =0 ;i<arr.length;i++){
            arr[i] =  sc.nextInt();
        }
        System.out.println();
    }

    static void marge_two_sorted_array(int arr1[],int  arr2[],int arr3[]){   //   MERGED BY FUNCTION 
        int n1 = arr1.length;
        int n2  = arr2.length;
        int i=0;
        int j = 0;
        int p =0;
        while(i<n1  && j<n2){
            if(arr1[i]<arr2[j])
                arr3[p++] =arr1[i++];
            else
                arr3[p++] = arr2[j++];
        } 
        while(i<n1){
            arr3[p++] = arr1[i++];
        }
        while(j<n2){
            arr3[p++] = arr2[j++];
        }
        
        System.out.println("\nmerged array___\n");
        print_array(arr3);
        
    }


    public static void main(String[] args) {

        System.out.println("\n\t merege two sorted  array \n ");
        Scanner  sc  = new Scanner(System.in);
        System.out.print("size  =  ");
        int n = sc.nextInt();
        
        int arr1[] =  new int[n];
        System.out.println("enter elements of array 1");
        taking_input(arr1, sc);
        int  n1  =  arr1.length;
        Arrays.sort(arr1); 
        print_array(arr1);
        
        
        System.out.print("\nsize  =  ");
        int k = sc.nextInt();
        int arr2[] =  new int[k];
        System.out.println("enter elements of array 2");
        taking_input(arr2, sc);
       int  n2  = arr2.length;
        Arrays.sort(arr2); 
        print_array(arr2);
        
        
        
        
        int arr3[] =new  int[n1+n2];
        marge_two_sorted_array(arr1,arr2,arr3);


        // int i=0;
        // int j = 0;
        // int p =0;
        // while(i<n1  && j<n2){
        //     if(arr1[i]<arr2[j])
        //         arr3[p++] =arr1[i++];
        //     else
        //         arr3[p++] = arr2[j++];
        // } 
        // while(i<n1){
        //     arr3[p++] = arr1[i++];
        // }
        // while(j<n2){
        //     arr3[p++] = arr2[j++];
        // }
        
        // System.out.println("\nmerged array___\n");
        // print_array(arr3);

        
    }
    
}
