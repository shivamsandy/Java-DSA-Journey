import java.util.Scanner;
public class t_square_sort {
    static void swap(int arr[], int i,int j){   // swaping
         int temp =arr[i];
         arr[i] = arr[j];
         arr[j] = temp;
    }  
    static void reverse_inplace(int arr[]){  //  inpace reversing 
        int i=0;int j=arr.length-1;
        while(i<j){
            swap(arr,i,j);
            i++;
            j--;
        }
        System.out.println("reversing ___");
        print_array(arr);

    }
    public static int[] sort_square(int arr[]){
        int n= arr.length;
        int left =0,right =n-1;
        int ans[] = new int [n];
        int k=0;
        while(left <=right){
            if(Math.abs(arr[left]) > Math.abs(arr[right])){
                ans[k++] = arr[left] *arr[left];
                left++;
            }
            else {
                ans[k++] = arr[right] *arr[right];
                right--;
            }
        }
    // int i =0;
    // int j=n-1;    // only for +integer
    // while(i<j){
    //     int temp =ans[i];
    //     ans[i] =ans[j];
    //     ans[j]= temp;
    //     i++;
    //     j--;
    // }
    print_array(ans);


    reverse_inplace(ans);

        
        return ans;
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
        System.out.println();

        System.out.println();
        
        print_array(arr);

        System.out.println("\n\n sorted_square ");
        sort_square(arr);
        // System.out.println(sort_square(arr));

        int x[] = new int [size];
        System.out.println("enter the elements   --- ");
        taking_input(x, sc);
        print_array(x);
        reverse_inplace(x);
        System.out.println();

    }
    
}