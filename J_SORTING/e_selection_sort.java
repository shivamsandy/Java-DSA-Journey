import java.util.Scanner;

public class e_selection_sort {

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

    static int smallest(int arr[],int k,int n ){
        int pos  =k;
        int small=arr[k];
        for(int i=k+1;i<n;i++){
            if(arr[i]<small){
                small=arr[i];
                pos =i;
            }
        }
        return pos;
    }


    static  void selection_sort(int arr[],int n){
        int k,pos,temp;
        for(k=0;k<n;k++){
            pos=smallest(arr, k, n);
            temp=arr[k];
            arr[k] = arr[pos];
            arr[pos] = temp;
        }
    }



    public static void main(String[] args) {
        Scanner sc  =  new Scanner(System.in);
        

        System.out.println("\nselection sort \n");

        System.out.println();


        System.out.print("enter size  : ");
        int n =sc.nextInt();

        int arr[] =  new int [n];
        taking_input(arr, sc);

        print_array(arr);
        System.out.println("\nselection.sort \n");

        selection_sort(arr, n-1);

        print_array(arr);
    }
    
}
