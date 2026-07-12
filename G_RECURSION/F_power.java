import java.util.*;

 
public class F_power {


    static int power(int base, int power){
        if(power==0) return 1;
        if(power ==1) return base;
    
        return power(base,power-1) *base;
    }
    public static void main(String[] args) {
        System.out.println("\nPOWER\n");

        Scanner  sc = new Scanner(System.in);
        System.out.println("enter base  : ");
        
        int  base =  sc .nextInt();
        System.out.println("enter power  : ");
        int  power =  sc .nextInt();

        System.out.println("value:  "+power(base,power));


    }
    
}