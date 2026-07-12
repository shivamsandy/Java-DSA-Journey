import java.util.Scanner;

public class E_sum_of_digit {



    public static int sum_digit_recursively(int n){
        if(n >=0 && n<=9) return n;

        return sum_digit_recursively(n/10) + n%10;
    }


    public static int sumDigit(int n){
        int sum  = 0;
        while(n!=0){
            int last_digit  = n%10;
            
            n/=10;
            sum= sum +last_digit;

        }
        return sum ;
    }




        public static void main(String[] args) {
        System.out.println("\nsum of digit  \n");

        Scanner  sc =  new Scanner(System.in);

        System.out.print("enter n : ");


        int n  = sc.nextInt();


        System.out.println("sum of digit non - recursively : "+ sumDigit(n));


        System.out.println("sum through recursive : "+sum_digit_recursively(n));



    }
    
}
