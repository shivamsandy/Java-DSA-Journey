


import java.util.*;
public  class h_sorted {

    static int[]  smallest_largest(int arr[]){
        System.out.println("sorted array");
        Arrays.sort(arr);
        for(int x :arr){
            System.out.println(x);
        }
        int ans[]  = {arr[0] ,arr[arr.length-1]};
    
        return ans;
    }

    static void taking_input(int arr[], Scanner sc){  // taking input
        for(int i=0;i<arr.length;i++){
            arr[i] = sc.nextInt();
        }                       
    }
    static void print_array(int arr[]){   // printing array 

        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i] +"  ");
        }

    }

    static boolean  is_sorted_array(int[] arr){  //  checking array is sorted or not 
        boolean check = true ;
        System.out.println();
        for(int i = 1;i<arr.length;i++){
            if(arr[i]<arr[i-1]){
                check = false;
                break;
            }
        }
        return check;

    }
    public static void main(String[] args) {
        
        System.out.println("\n\n\tSORTED_ARRAY\n");

        Scanner sc = new Scanner(System.in);
        int arr[] = new int[5];
        System.out.println("enter your array ___");
        System.out.println();
        taking_input(arr,sc);
        System.out.println();
        System.out.println("\nyour array ___");
        print_array(arr);
        System.out.println("\n\n");
        System.out.println("is sorted  "+is_sorted_array(arr));
        System.out.println();


        // smallest_largest(arr);
        

        int ans[] =  smallest_largest(arr);
        System.out.println("smallest "+ans[0]);
        System.out.println("smallest "+ans[1]);



    }
    
}
