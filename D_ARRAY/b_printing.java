import java.util.Scanner;

import input.e_taking_input;

public class b_printing {

    public static void main(String[] args) {
        e_taking_input it = new e_taking_input();

        System.out.println("\nPRINTING ARRAY USING LOOPS ___  ");
        Scanner sc = new Scanner(System.in);
        System.out.println("\n");

        System.out.println("size : ");
        int x = sc.nextInt();
        int arr[] = new int[x];
        it.taking_input(arr, sc);
        it.print_array(arr);
        sc.close();


        

        
    }
}