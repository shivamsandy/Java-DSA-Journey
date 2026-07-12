import java.util.Scanner;


public class D_fibonacci_ {

    static int fibbonaci_series(int n){
        if(n==0 || n ==1){
            return n;
        }
         



        return fibbonaci_series(n-1) +fibbonaci_series(n-2);
    }

    public static void main (String[] args){
        Scanner sc = new Scanner(System.in);


        System.out.println("\n FIBBONACI SERIES \n");

         System.out.println("enter n = ");

        int n = sc.nextInt();

        System.out.println("fibbonaci series : "+fibbonaci_series(n));




        for(int i=0;i<=n;i++){
            System.out.println(fibbonaci_series(i));
        }





    }
    
}
