import java.util.Scanner;

public class a_basic {
    public static void main(String[] args) {

        System.out.println();
        System.out.println("\n\nRAMAYAN___");
        System.out.println("     the epic ");
        System.out.println("");
        System.out.println("the new begnning in java ");
        System.out.println();
        System.out.println("now this is endless\n\n");
        Scanner   sc  = new Scanner(System.in);
        System.out.println("enter n  =  ");
        int n = sc.nextInt() ;
        int ans  = 0;
        for(int i= 0;i<=n;i++){
            ans +=i;
        }
        System.out.println("sum through loop having high time complexity  ");
        System.out.println("sum  = "+ans);
        System.out.println();

        System.out.println("sum  having less time complexity");
        ans  = n*(n+1)/2;
        System.out.println("sum  " +ans );
        

        

        
        
        
    
    }
    
}
