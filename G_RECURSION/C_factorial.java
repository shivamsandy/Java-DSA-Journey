// package H_RECURSION;

import java.util.Scanner;

public class C_factorial {


    static int factorial(int n){

        // base case

        if(n ==  0) return 1;


        return n* factorial(n-1);

  

    }
    



    public static void main(String[] args) {
        

        System.out.println("\n\n\t FACTORIAL \n ");

        Scanner SC = new Scanner(System.in);

        System.out.print("\n enter n =  ");
        

        int n =  SC.nextInt();

        factorial(n);
        System.out.print("factorial of "+n +" is : " +factorial(n));



    }
}
