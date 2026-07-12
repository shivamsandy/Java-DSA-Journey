import java.util.Scanner;

public class d_remove_duplicates {      

    static int remove_duplicates(int arr[]){   ///   ERROR 

        int i =0;
        for(int j=1;j<arr.length;j++){
            if(arr[i] != arr[j]){
                int temp =arr[i+1];
                arr[i+1] =arr[j];
                arr[j] =temp;
                i++;

            }

        }
        return  i+1;
    }   

    

    static void taking_input(int arr[],Scanner sc){
        for(int i =0 ;i<arr.length;i++){
            arr[i] =  sc.nextInt();
        }
        System.out.println();
    }

    static void print_array(int arr[]){
        System.out.println();
        for(int i =0  ;i<arr.length;i++){
            System.err.print(arr[i] +"  ");
        }

    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("size  = ");
        int size  = sc.nextInt();
        int arr[] = new int[size];
        System.out.println("enter your array ___");
        
        taking_input(arr,sc);

        System.out.println();
        System.out.println("\nyour array ___");
        print_array(arr);

        System.out.println();

        
         System.out.println(remove_duplicates(arr));

         print_array(arr);


    }
    
}
