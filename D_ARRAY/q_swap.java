import java.util.*;
public class q_swap {
    static void swap_(int a,int b){    //  swap method
        System.out.println("original value before swap");
        System.out.println("\n\na = "+a);
        System.out.println("\n\nb = "+b);

        System.out.println("after swaped\n");
        
        int temp =a;
        a=b;
        b=temp;

        System.out.println("\n\na = "+a);
        
        System.out.println("\n\nb = "+b);
        System.out.println();
    }
    static void swap_without_third_variable(int a,int b){   

        System.out.println("original value before swap");
        System.out.println("\n\na = "+a);
        System.out.println("\n\nb = "+b);

        System.out.println("after swaped\n");
        a =a+b;
        b=a-b;
        a=a-b;

        
         
        System.out.println("\n\na = "+a);
        
        System.out.println("\n\nb = "+b);
        System.out.println();
    
        

    }


    public static void main(String[] args) {   // main
        
        System.out.println("\n\tSWAP\n");
        Scanner sc = new Scanner(System.in);
        int a,b;
        a = sc.nextInt();
        b = sc.nextInt();
        
        System.out.println("\n\na = "+a);
        System.out.println("\n\nb = "+b);

        swap_(a, b);


        swap_without_third_variable(a,b);



        
    }
    
}
