import java.util.Scanner;
public class I_k_multiple {


    static void multiple(int num, int k){
        if(k==0){
            return ;
        }
        

        multiple(num, k-1);
        System.out.println(num*k);

       
    }

    public static void main(String[] args) {
        System.out.println(" \n k_multiple \n");
        Scanner sc  =  new  Scanner(System.in);

         System.out.print("num  : ");
        int num  = sc.nextInt();
        System.out.print("multiple : ");
        int k  =sc.nextInt();


        System.out.println("\n");
        System.out.println("multiple  :  ");


        multiple(num, k);




    }
    
}
