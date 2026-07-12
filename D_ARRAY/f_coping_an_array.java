import java.util.Arrays;

public class f_coping_an_array {
    static void print_array(int arr[]){
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+"  ");
        }
        System.out.println();
    }
    public static void main(String[] args) {
        System.out.println("\nCOPING AN ARRAY \n");
    int arr[] = new int [5];
    arr[0] = 1;
    arr[1] = 2;
    arr[2] = 3;
    arr[3] = 4;
    arr[4] = 5;
    System.out.println("original array__");
    print_array(arr);

    int brr[] = arr.clone();     //coping an array   DEEP COPY
    // int brr[] = arr;         //  shallow coping
    System.out.println("copied array ___");
    print_array(brr);
    brr[0]=0;
    brr[1]=0;
    System.out.println("copied array after changing array ");
    print_array(brr);
    System.out.println("original array after changing copied array ");
    print_array(arr);


    System.out.println("some other  method of coping an array \n");
    int crr[] = Arrays.copyOfRange(arr,0,2);
    print_array(crr);
    
    }
    
}
