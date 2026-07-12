import java.util.*;

public class d_max {
    static int max_search(int arr[]){   //  function to find the maximum 

        int max =arr[0];   //max =lnteger.min_value;  

        for(int i=0;i<arr.length;i++){
            if(arr[i]>max){
                max= arr[i];   
            }
        }
        return max;
    }


    
    public static void main(String[] args) {
    System.out.println("\n\nmaximum ELEMENT IN ARRAY \n");  
    System.out.println();

    
    int arr[] = {2,4,5,6,7,8,12,};
    int max =arr[0];

    for(int x : arr){
        System.out.println(x);
        
    }

    for(int i=0;i<arr.length;i++){
        if(arr[i]>max){
            max= arr[i];   
        }
    }

    System.out.println("maximum = "+max);
    System.out.println();
    System.out.println("\n SEACH ELEMENT IN ARRAY ");


    int brr[] = {2,3,4,5,55,3,77,88,99,00,2,5,76,67};
    int search;


    Scanner sc  = new Scanner(System.in);
    System.out.print("search = ");
    search =sc.nextInt();
    for(int i=0; i<brr.length;i++)
    {
        if (search == brr[i]){
            System.out.println(search +"  found at "+i);
            break;
        }
    }


    System.out.println("\n\nmax = "+max_search(brr));  // calling a function 



    }
}


