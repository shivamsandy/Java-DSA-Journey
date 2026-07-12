import java.util.*;



public class u_reverse{

    static void reverse_using_third(int arr[]){
        int n =arr.length;
        int ans[] = new int [n];
        int j=0;
        for(int i=n-1;i>=0;i--){   //    arra.length -1  represent index number 
            ans[j++] = arr[i];
        }
        System.out.println("reversed array using_third_array__");

      print_array(ans);

        System.out.println();



        // System.out.println("using while_loop_to reverse");  //  this is also inplace reversing 
        // int i=n-1;j=0;
        // while(i>=0){
        // ans[j++] = arr[i--];
        // }
        // print_array(ans);

        
    } 

    
       static void swap(int arr[] ,int i,int j){  // swap function
        int temp = arr[i];
        arr[i] =arr[j];
        arr[j] = temp;
    }


    static void reverse_inplace(int arr[]){  //  inpace reversing 
        int i=0;int j=arr.length-1;
        while(i<j){
            swap(arr,i,j);
            i++;
            j--;
        }
        print_array(arr);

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
        System.out.println();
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

        System.out.println();
        reverse_using_third(arr);


        System.out.println("reverse inplace__");
        reverse_inplace(arr);

        
    }
    
}

