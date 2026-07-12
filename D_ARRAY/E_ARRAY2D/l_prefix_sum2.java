import java.util.Scanner;
public class l_prefix_sum2 {


    static int find_sum_3(int[][] matrix ,int l1,int r1, int l2, int r2){       // ERROE
        int left = 0 ,up =0,left_up =0;
        find_prefix_sum_matrix(matrix);

        if(l1>=1)up = matrix[l1-1][r2];
        if(r1>=1)left = matrix[l2][r1-1];
        if(l1>=1 && r1 >=1)left_up = matrix[l1-1][r1-1];

        int sum = matrix[l2][r2] - left - up + left_up;

        return sum;
    }


    static int find_sum_1(int matrix[][], int l1,int r1,int l2, int r2){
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



    static int find_sum_2(int matrix[][], int l1,int r1,int l2, int r2){
        int sum =0;
         find_prefix_sum_matrix(matrix);
         for(int i=l1;i<=l2;i++){
            if(r1 >= 1)
            sum += matrix[i][r2] - matrix[i][r1-1];
            else
            sum += matrix[i][r2];
         }
        return sum ;
    }
    static void find_prefix_sum_matrix(int [][] matrix){
        int r =  matrix.length;
        int c = matrix[0].length;
        // traverse horizontally to calculate row-wise prefix sum 
        for(int i=0;i<r;i++){
            for(int j =1;j<c;j++){
                
                matrix[i][j] += matrix[i][j-1];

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
        
        Scanner sc = new Scanner (System.in);
        System.out.println("\n\tprefix sum ___\n");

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
        System.out.println("find sum 1 = "+find_sum_1(matrix , l1,r1,l2,r2));
        System.out.println("find sum 2 = "+find_sum_2(matrix , l1,r1,l2,r2));
        System.out.println("find sum 3 = "+find_sum_3(matrix , l1,r1,l2,r2));

    }
    
}
 
    

