import java.util.*;
public class c_addition {

    static void add(int arr[][],int r1,int c1,int brr[][],int r2,int c2){
        if(r1 !=r2 || c1 !=c2){
            System.out.println("wrong input --- addition not possible ");
            return;
        }
        int [][] sum = new int [r1][c1];
        for(int i=0;i<r1;i++){   // row number 
            for(int j=0;j<c1;j++){    //  column number 
                sum[i][j]= arr[i][j] + brr[i][j];
            }
        }
        print_array(sum);
    }



    static void taking_input(int arr[][],int r1,int c1,Scanner sc){
        for(int i=0;i<r1;i++){
            for(int j=0;j<c1;j++){
                arr[i][j] = sc.nextInt();
            }
        }

    }

    static void print_array(int arr[][]){  //
        for(int i=0;i < arr.length; i++){    //   rows
            for(int j=0;j < arr[i].length; j++){  // column
                
                System.out.print(arr[i][j]+"  ");
            }
            System.out.println("\tcolumn");
        }

    }

    public static void main(String[] args) {
        System.out.println("\n\n\tADDITION OF MATRIX     \n");
        Scanner sc = new Scanner(System.in);
        System.out.println("enter no of rows and column of  1 matrix\n");
        System.out.print(" rows = ");
        int r1 = sc.nextInt();
        System.out.print("column = ");
        int c1 = sc.nextInt();
        int arr[][] = new int[r1][c1];
        taking_input(arr,r1,c1,sc);
        
        System.out.println("enter no of rows and column of  2 matrix\n");
        System.out.print("r2 rows =");
        int r2 = sc.nextInt();
        System.out.print("c2 column = ");
        int c2 = sc.nextInt();
        int brr[][] = new int[r2][c2];
        
            for(int i=0;i<r2;i++){
                for(int j=0;j<c2;j++){
                    brr[i][j] = sc.nextInt();
                }
            }

            System.out.println("matrix 1");
            print_array(arr);
            System.out.println("matrix 2");
        print_array(brr);
        System.out.println("\n");

        System.out.println("sum of  2 matrix ___ ");
        add(arr, r1, c1, brr, r2, c2);


    }
    
}