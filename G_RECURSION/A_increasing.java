// package H_RECURSION;




import java.util.* ;
public class A_increasing{

    static void  printIncreacing(int n ){

   //  base case 

        if (n ==  1 ){    
            System.out.println(1);
            return ;   
        }

//  recurssive work 

printIncreacing(n-1);  
System.out.println(n);
    }
     
 
    public static void main(String[] args) {
        

        System.out.println();
        System.out.println("\n\n\t  RECURION \n");
        Scanner sc =  new Scanner (System.in);
        int n  = sc .nextInt();


        System.out.println(); 

        printIncreacing(n);

         


    }

    
}
