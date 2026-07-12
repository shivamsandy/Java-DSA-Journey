import java.util.Scanner;

public class c_duplicates {
    static void taking_input(int arr[],Scanner sc){
        for(int i =0 ;i<arr.length;i++){
            arr[i] =  sc.nextInt();
        }
        System.out.println();
    }

    static void print_array(int arr[]){
        for(int i =0  ;i<arr.length;i++){
            System.err.print(arr[i] +"  ");
        }

    }


    public static void main(String[] args) {

        System.out.println("\n\t duplicates \n");
        Scanner sc  =  new Scanner(System.in);
        System.out.println(" enter size  =  ");
        int  size =  sc.nextInt();
        int arr[] = new int[size];

        System.out.println("enter elements");

        taking_input(arr,sc);
        print_array(arr);


        boolean flag  =  false;
      
        

        for(int i =0 ;i<arr.length ;i++){
            for(int j = i+1;j<arr.length;j++){
                if(arr[i] == arr[j]){
                    System.out.println("\nduplicate is "+arr[i]);
                    flag = true;
                } 
            }
           
        }
 

        if(flag ==  false){
            System.out.println("duplicates is not  present \n");
        }else{
            System.out.println(" duplicates is  present" );
        }








    }
    
}
