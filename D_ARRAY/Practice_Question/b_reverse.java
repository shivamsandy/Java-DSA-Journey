import java.util.Scanner;

public class b_reverse {

 
    static void reversed(int arr[]){
        int l = arr.length;
        int n  = Math.floorDiv(l,2);
        int temp;
        for(int i =0;i<n;i++){
            temp = arr[i];
            arr[i] = arr[l-1-i];
            arr[l-1-i] = temp;
        }
    }






    static void taking_input(int arr[],Scanner sc){
        for(int i =0;i<arr.length;i++){
            arr[i] = sc.nextInt();
        }
    }

    
    public static void main(String[] args) {
        System.out.println("reverse array");
        Scanner sc  =  new Scanner(System.in);
        System.out.println("size  = ");
        int size  = sc.nextInt();
        int arr[] =  new int[size];
System.out.println(" enter elements \n");
        taking_input(arr,sc);

        for(int elements :arr){
            System.out.print(elements +" ");
        }

        System.out.println();
        reversed(arr);

        
        System.out.println("\n reversed___");
        for(int elements :arr){
            System.out.print(elements +"  ");
        }



/*
        int l = arr.length;
        int n  = Math.floorDiv(l,2);

        int temp;

        for(int i =0;i<n;i++){
            temp = arr[i];
            arr[i] = arr[l-1-i];
             arr[l-1-i] = temp;
        }


        System.out.println("\n reversed___");
        for(int elements :arr){
            System.out.print(elements +"  ");
        }

    
        */

        System.out.println();

        System.out.println("\n\tthe end \n\n");






    }
    
}
