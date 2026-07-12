import java.util.Scanner;

public class n_first_repeat {
    static int first_repeat(int arr[]){
        int n = arr.length;
        for(int i=0;i<n;i++){
            for(int j=i+1;j<n;j++){
                if(arr[i]==arr[j])
                {
                    return arr[i];
                }
            }
        }
        return -1;
    }
    static void taking_input(int arr[], Scanner sc){
        for(int i=0;i<arr.length;i++){
            arr[i] = sc.nextInt();
        }
    }
    static void print_array(int arr[]){
        for(int i= 0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
    }
    public static void main(String[] args) {
        System.out.println("\n print the first reapting element in array \n");


        Scanner sc = new Scanner(System.in);
        int x;
        System.out.println("enter size = ");
        x = sc.nextInt();


        int arr[] =  new int [x];



        System.out.println("enter  your elements of an array__ ");
        for(int i=0;i<arr.length;i++){             // taking input in an array 
            arr[i] = sc.nextInt();
        }
        System.out.println("your array __\n");
        for(int j : arr){                           //   printing an array 
            System.out.print(j+" ");

        }

        System.out.println("\n\n the first_repeating_number  = "+first_repeat(arr));
        
    }
    
}
 