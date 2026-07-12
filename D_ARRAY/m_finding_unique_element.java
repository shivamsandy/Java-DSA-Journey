import java.util.Scanner;

public class m_finding_unique_element {
    static int find_unique(int arr[]){
        int x  =arr.length;
        int ans =-1;
        for(int i=0;i<x;i++){
            for(int j =i+1; j<x;j++){
                if(arr[i] == arr[j]){
                    arr[i] =-1;
                    arr[j] = -1;
                }
            }

        }
        for(int i=0;i<x;i++){
            if(arr[i]>0){
                ans =arr[i];
            }
        }

        return ans;
    }

    static void taking_input(int arr[], Scanner sc){
        System.out.println("enter elemnets __");
        for(int i=0;i<arr.length;i++){
            arr[i] = sc.nextInt();
        }
        System.out.println();
    }

    public static void main(String[] args) {
        System.out.println("\n\n \t ARRAY_MANIPULATION\n\n");
        Scanner sc = new Scanner(System.in);
        System.out.print("\nenter your size = ");
        int n = sc.nextInt();
        int arr[] = new int[n];
        taking_input(arr, sc);
        System.out.println();
        System.out.println("unique array = "+find_unique(arr));


    
    }
    
}