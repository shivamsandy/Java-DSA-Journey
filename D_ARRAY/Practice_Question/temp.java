import java.util.*;
public class temp {    
    static void  input_array(int arr[],Scanner sc){
        for(int i=0;i<arr.length;i++){
            arr[i] =  sc.nextInt();

        }
    }
    static void display_array(int arr[]){
        Arrays.sort(arr);
            System.out.println();
            for(int i=0;i<arr.length;i++){
                System.out.print(arr[i]+"  ");
            }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("size  = ");
        int x  =  sc.nextInt();
        int arr1[] = new int[x];
        input_array(arr1,sc);
        int n1  = arr1.length;
        display_array(arr1);

        System.out.println();

        System.out.print("size arr2  = ");


        int y  =  sc.nextInt();
        int arr2[] = new int[y];
        input_array(arr2,sc);
        int n2  =  arr2.length;
        display_array(arr2);

        System.out.println();

        int arr3[] = new int[n1+n2];

        int i=0;
        int j=0;
        int p=0;


        while(i<n1  && j<n2){
            if(arr1[i]<arr2[j]){
                arr3[p++] =arr1[i++];
            }
            else{
                arr3[p++] = arr2[j++];
            }
        }
        while(i<n1){
            arr3[p++] = arr1[i++];
        }
        while(j<n2){
            arr3[p++] = arr2[j++];
        }

    for(int k=0;k<arr3.length;k++){
        System.out.print(arr3[k]+" ");
    }
//  MERGED  TWO SORTED ARRAY   USING WHILE LOOPS 
    






    }
    
}
