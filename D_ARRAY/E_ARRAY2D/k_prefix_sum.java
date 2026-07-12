import java.util.Scanner;

public class k_prefix_sum {

     


    static int find_rectangle_sum(int matrix[][], int l1,int r1,int l2, int r2){
        int sum =0;
        for(int i=l1;i<=l2;i++)
        {
            for(int j=r1;j<=r2;j++)
            {
                sum += matrix[i][j];
            }
        }
        return sum ;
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
        
        Scanner sc = new Scanner (System.in);

        System.out.println("\n\n\t ");
        System.out.println("entere rows and column ");
        int rows  =  sc.nextInt();
        int column  =  sc.nextInt();
        int matrix[][] = new int [rows][column];
        System.out.println("\n enter rows * column elements");
        for(int i=0;i<rows;i++){ 
            for(int j=0;j<column;j++){
                matrix[i][j] = sc.nextInt();
            }
            System.out.println(" ");
        }
        print_array(matrix);
        System.out.println("\\n");
        System.out.println("enter first cordinates : ");
        int l1 =  sc.nextInt();
        int r1 = sc.nextInt();
        System.out.println("enter second cordinates : ");
        int l2  =sc.nextInt();
        int r2  =sc.nextInt();
        System.out.println("find sum  = "+find_rectangle_sum(matrix , l1,r1,l2,r2));

    }
    
}
