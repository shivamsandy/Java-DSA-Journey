import java.util.*;
public class f_matrix_multiplication {
    static void multiplication(int arr[][],int r1,int c1,int brr[][],int r2,int c2){
        if(c1 != r2){
            System.out.println("multiplication not possible \n");
            return;
        }
        int [][] multi = new int [r1][c2];
        for(int i=0;i<r1;i++){    //  rows
            for(int j=0;j<c2;j++){   //  column
                
                for(int k=0;k<c1;k++){
                    multi[i][j] +=(arr[i][k] *brr[k][j]);

                }


            }
        }
        System.err.println("multiplication matrix_");
        print_array(multi);
    }



    static void print_array(int arr[][]){  
        for(int i=0;i < arr.length; i++){    //   rows
            for(int j=0;j < arr[i].length; j++){  // column
                
                System.out.print(arr[i][j]+"  ");
            }
            System.out.println("\tcolumn");
        }

    }


    public static void main(String[] args) {
        System.out.println("\n\n\ntMULTIPLICATION_OF_MATRIX\n");
System.out.println("enter rows and column for matrix 1");
        Scanner sc = new Scanner(System.in);
        int r1 =  sc.nextInt();
        int c1 = sc.nextInt();
        System.out.println("enter matrix__");
        int arr[][ ] =  new int [r1][c1];
        for(int i= 0;i<r1;i++){  //  input
            for(int j=0;j<c1;j++){
                arr[i][j] = sc.nextInt();
            }
            System.out.println();
        }
        
        print_array(arr);
        
        System.out.println();


        System.out.println("enter rows and column for matrix 1");
        // Scanner sc = new Scanner(System.in);
        int r2 =  sc.nextInt();
        int c2 = sc.nextInt();
        System.out.println("enter matrix 2__");
        int brr[][ ] =  new int [r2][c2];
        for(int i= 0;i<r2;i++){  //  input
            for(int j=0;j<c2;j++){
                brr[i][j] = sc.nextInt();
            }
            System.out.println();
        }
        print_array(brr);

        multiplication(arr, r1, c1, brr, r2, c2);


    }
    
}