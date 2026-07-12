import java.util.*;



public class J_series_sum {



    static int alternate_series_sum(int n ){
        if(n ==0) return  0;
        if(n%2==0){
            return alternate_series_sum(n-1) -n;
                } else{
                    return alternate_series_sum(n-1) + n;
                }        
    }

    static int series_sum(int n){
        if(n==0) return 0;

        return series_sum(n-1) + n;
    }




    public static void main(String[] args) {
        Scanner sc  =  new Scanner(System.in);

        System.out.print("enter n = ");
        int n =  sc.nextInt();

        System.out.println("series sum = "+series_sum(n));

        System.out.println();
        
        System.out.println("alternate sum = "+alternate_series_sum(n));


    }
    
}
