import java.util.Scanner;


public class K_GCD_ {

    static int gcd(int x,int y){
        while(x%y !=0){
            int rem = x%y ;
            x = y ;
            y = rem ;
        }
        return y ;
    }

    static int r_gcd(int x,int y ){
        if(y==0){
            return x;
        }
        return r_gcd(y,x%y);
    }

    public static void main(String[] args) {
        
    System.out.println("\n  GCD\n");


    Scanner sc  =  new Scanner (System.in);

    System.out.println("enter nuber    x :  ");
    int  x  = sc.nextInt();

    System.out.println("enter nuber    y :  ");
    int y  = sc.nextInt();
    
    System.out.println("gcd   = " + gcd(x,y)  ) ;
    
    System.out.println("r__gcd   = " + r_gcd(x,y)  ) ;

    }
    
}
