


import java.util.Scanner;

public class B_decreasing  {

    static void print_decreasing(int n ){
        //  base case 
        if(n  == 1){
            System.out.println(1);
            return;
        }
        

        //  self work 
        System.out.println(n);
    

        //  recurssive work  
        print_decreasing(n-1);


    }
    public static void main(String[] args) {
        
  

        System.out.println("natural number ");

        Scanner sc  =  new Scanner(System.in);
        System.out.print("enter n   = ");
        int n = sc.nextInt();


        System.out.println("\n");

        print_decreasing(n);

        System.out.println();
        System.out.println("printin using for looop");
        System.out.print("enter x  = ");

        int x =  sc.nextInt();
        System.out.println();
         
        for(int i=x ;i>=1;i--){
            System.out.println(i);
        }



    }
    
}
