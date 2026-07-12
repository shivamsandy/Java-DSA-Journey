import java.util.Scanner;

public class b_user_input{


    static void taking_input(int arr[][],int rows ,int columns,Scanner sc){
        System.out.println("enter rows *column elements ");
        // Scanner sc = new Scanner(System.in);
        for(int i=0;i<rows;i++){
            for(int j=0;j<columns;j++){
                arr[i][j] =sc.nextInt();

            }
        }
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


        System.out.println("\n\n\t example \n");
        int arr2[][] = new int[2][2];
        arr2[0][0]=1;
        arr2[1][1]=3;
        arr2[1][0]=25;
        arr2[0][1]=20;
        print_array(arr2);
        
        int rows, columns;
        System.out.print("rows = ");
        Scanner sc = new Scanner(System.in);
        rows = sc.nextInt();
        System.out.print("column = ");
        columns = sc.nextInt();


        int arr[][] = new int [rows][columns];
        taking_input(arr,rows, columns,sc);
        System.out.println("\n\n");
        print_array(arr);
    }
}
