import java.util.Scanner;

public class f_insertion_sort {


       static void taking_input(int arr[],Scanner sc){
        System.out.println("\n enter elements  : ");

        for(int i  =0;i<arr.length;i++){
            arr[i] = sc.nextInt();
        }
    }

    static void print_array(int arr[]){
        for(int i= 0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
    }


    static void insertion_sort(int a[],int n){


        for(int i=1;i<n;i++){
            int j=i;
            while(j>0 && a[j]<a[j-1]){
                int temp  = a[j];
                a[j] = a[j-1];
                a[j-1]= temp;
                j--;
            }
        }
    }



    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        

        System.out.println("\ninsertion_sort\n");

        int n  = sc.nextInt();
        System.out.println("size  : ");

        int a[] =  new int [n];

        taking_input(a, sc);
        print_array(a);
        System.out.println();

        insertion_sort(a, n);

        print_array(a);




    }
    
}
