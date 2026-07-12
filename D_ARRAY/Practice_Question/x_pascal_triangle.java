import java.util.*;
public class x_pascal_triangle{


    int ncr(int row ,int column){

        
        return 0;
    }
    public static void main(String[] args) {
        Scanner  sc  =  new Scanner (System.in);
        System.out.println("\n ROWS  = ");
        int rows  =sc.nextInt();
        ;
        // int space = 0;
        for(int i=0;i<rows;i++){

            for(int space=0;space<rows-i;space++){
                System.out.print(" ");
            }
            int num =1;

            for(int j=0;j<=i;j++){
                System.out.print(num+" ");
                num =num*(i-j)/(j+1);
            }
            System.out.println();

        }
        System.out.println( "\nPRINT ELEMENT");
        
    }
    
}
