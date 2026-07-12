import java.util.Scanner;

public class b_taking_input {
    public static void main(String[] args) {
        System.out.println("\n\t taking input");

        System.out.println();


        Scanner sc  = new Scanner(System.in);
       System.out.println("sum  of two numbers \n\n");
       
       System.out.print("a  = ");
        int a  =  sc.nextInt();

        System.out.print("b  =  ");
        float b = sc.nextFloat();


         double sum  =  a+b;
         System.out.print("sum  =  "+sum);
    }
    
}
