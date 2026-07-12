import java.util.Scanner;

public class s_sort_even_odd {
    static void swap(int arr[], int i,int j){
        int temp =arr[i];
        arr[i] = arr[j];
        arr[j] = temp;

    }
    static void sort_even_odd(int arr[]){
        int n = arr.length;
        int left =0;
        int right = n-1;
        while(left<right){
            if(arr[left] %2 == 1 && arr[right] %2 == 0){
                swap(arr, left, right);
                left++;
                right--;
            }
            if(arr[left] %2 == 0){
                left ++;
            }
            if(arr[right] %2 == 1){
                right --;
            }

        }


    }
    static void print_arr(int arr[]){
        System.out.println("\nyour array__");
        for(int i =0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }

    static void input_array(int arr[],Scanner sc){
        System.out.println("\nenter your element \n");
        for(int i=0;i<arr.length ;i++){
            arr[i] = sc.nextInt();
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("\n\nsort_even_odd\n\n");
        System.out.print("enter size = ");

        int x =sc.nextInt();
        int arr[] = new int [x];
        
        input_array(arr,sc);
        System.out.println("\n");
        print_arr(arr);


        System.out.println("\nsorted array ___");
        sort_even_odd(arr);
        print_arr(arr);
        
    }
    
}




