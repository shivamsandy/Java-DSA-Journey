import java.util.*;
public class e_transpose {   // it works on only square matrix ____

    static void  find_transpose(int arr[][],int r1,int c1){
        System.out.println();
        int ans[][] = new int [c1][r1];  //rows become column and column becomes rows
        for(int i=0;i<c1;i++){
            for(int j=0;j<r1;j++){
                ans[i][j] = arr[j][i];
            }
        }
    print_array(ans);
    }

    static void find_transpse_inplace(int arr[][], int r1,int c1){    //  swap value along diagonals
       
        for(int i=0;i<c1;i++){
            
            for(int j=i;j<r1;j++){
                // using swap for inplace transpose 
                int temp =  arr[i][j];
                arr[i][j] = arr[j][i];
                arr[j][i]= temp;
            }
            System.out.println();
        }

        print_array(arr);

    }




    static void print_array(int arr[][]){
        System.out.println("your array_");
        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr[i].length;j++){
                System.out.print(arr[i][j]+"    ");
            }
            System.out.println("\n");
        }
    }
    public static void main(String[] args) {
        System.out.println("\n\n\nTRANSPOSE_OF_MATRIX\n\n");

        System.out.println("it works on only SQUARE MATRIX _____\n");
        System.out.println("enter rows and column for matrix 1");
                Scanner sc = new Scanner(System.in);
                int r1 =  sc.nextInt();
                int c1 = sc.nextInt();
                System.out.println("enter r*c elements in  matrix__");
                int arr[][ ] =  new int [r1][c1];
                for(int i= 0;i<r1;i++){  //  input
                    for(int j=0;j<c1;j++){
                        arr[i][j] = sc.nextInt();
                    }
                    System.out.println();
                }
                print_array(arr);

                System.out.println("transpose _matrix ___\n");
                find_transpose(arr,r1,c1);
                System.out.println("\n transpose in_place___\n");
                find_transpse_inplace(arr, r1, c1);

    }

    
}