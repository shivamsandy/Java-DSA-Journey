// package input;
        import java.util.Scanner;

public class e_taking_input {
    
    public static void taking_input(int arr[], Scanner sc){
        for(int i=0;i<arr.length;i++){
            arr[i] = sc.nextInt();
        }
    }

    public  static void print_array(int arr[]){
        for(int i= 0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
    }

    public static void main(String[] args){
        System.out.println("\nTAKING INPUT IN AN ARRAY \n");
        Scanner sc = new Scanner(System.in);

        int arr[] =  new int [5];


        System.out.println("enter  your elements of an array__ ");
        for(int i=0;i<arr.length;i++){             // taking input in an array 
            arr[i] = sc.nextInt();
        }
        System.out.println("your array __");
        for(int x : arr){                           //   printing an array 
            System.out.print(x+" ");

        }
System.out.println("\n\n");
        System.out.println("TAKING INPUT THROUGH FUNCTIONS ");
        System.out.println();

        System.out.println("enter your array ________ ");
        System.out.println();
        int brr[] = new int [5];
        taking_input(brr,sc);
        System.out.println("your array __");
        print_array(brr);
    
        
    }
}
