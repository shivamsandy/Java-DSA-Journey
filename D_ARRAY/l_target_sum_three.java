import java.util.Scanner;

public  class l_target_sum_three{

    static int pair_sum(int arr[] ,int target){
        int n = arr.length;
        int ans = 0;
        for(int i=0;i<=n-1;i++){
            for(int j=i+1;j<n;j++){
                for(int k=j+1;k<n;k++){
                    if(arr[i] +arr[j]+arr[k] == target){
                        ans++;
                    }
                    
                }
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
        System.out.println("\n\t TARGET_SUM \n");
        Scanner sc = new Scanner(System.in);
        System.out.print("\nenter your size = ");
        int n = sc.nextInt();
        int arr[] = new int[n];

        taking_input(arr,sc);
        int target;
        System.out.print("target = ");
        target = sc.nextInt();
        System.out.println("target sum pair = "+pair_sum(arr, target));


    }
}