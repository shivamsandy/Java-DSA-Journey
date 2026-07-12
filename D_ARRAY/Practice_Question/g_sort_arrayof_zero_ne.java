import java.util.Scanner;

public class g_sort_arrayof_zero_ne {



    public static void main(String[] args) {
        System.out.println();


        Scanner  sc = new Scanner (System.in);
        System.out.print("size = ");
        int x  =  sc.nextInt();
        int arr[] =  new int[x];

        for(int i = 0;i<arr.length;i++){
            arr[i] =  sc.nextInt();
        }
        System.out.println();
        int n =  arr.length;
        

        for(int j : arr){
            System.out.println(j);
        }

        System.out.println("\n\n");
    




        // //   BASIC APPROACHS
        // 1. USING COUNTER METHOD 
        // 2. USING SORTING 
        // 3. USING DUTCH FLAG MGO


        int count0 = 0, count1 = 0, count2 = 0;

        // USING COUNTER METHOD 

        
        for (int num : arr) {
            if (num == 0) {
                count0++;
            } else if (num == 1) {
                
                count1++;
            } else if (num == 2) {
                count2++;
            }
        }


       int i=0;
       while (count0-- > 0) {
        arr[i++] = 0;
    }
    while (count1-- > 0) {
        arr[i++] = 1;
    }
    while (count2-- > 0) {
        arr[i++] = 2;
    }

    for (int num : arr) {
        System.out.print(num + " ");
    }
    System.out.println();
    



    }
}
    

