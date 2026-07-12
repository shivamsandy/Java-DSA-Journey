// move all the zeros of array to the end


import java.util.Scanner;

public class n_move_all_zeros {


    static void sort_fruit(String[] fruit){  /// selection _sort
        int n  = fruit.length;

        for(int  i=0;i<n-1;i++){
            int min_idx = i;
            for(int j=i+1;j<n;j++){
                if(fruit[j].compareTo(fruit[min_idx])<0){
                    min_idx = j;
                }
            }

            // swap
            String temp  = fruit[i];

            fruit[i] = fruit[min_idx];
            fruit[min_idx] = temp;

        }
    }

    static void move_zeros(int a[],int n){   // use bubble sort algorithm 
        for(int i=0;i<n-1;i++){
            for(int j=0;j<n-i-1;j++){
                if(a[j]==0 && a[j+1]!=0){
                    int temp  = a[j];
                    a[j]=a[j+1];
                    a[j+1]= temp;
                }

            }
        }
    }

        
    static void taking_input(int arr[],Scanner sc){
        System.out.println("\n enter elements  : ");

        for(int i  =0;i<arr.length;i++){
            arr[i] = sc.nextInt();
        }
    }

    static void print_array(int arr[]){
        for(int i= 0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
    }





    public static void main(String[] args) {
        Scanner sc  =  new Scanner(System.in);
        System.out.println("size  : ");
        int n = sc.nextInt();

        int a[] = new int[n];

        taking_input(a, sc);

        print_array(a);
        move_zeros(a, n);

        System.out.println();


        print_array(a);


        String  [] fruit  ={ "kiwi" , "mango","guava","litchi "," apple" ," banana"};


        sort_fruit(fruit );
        System.out.println();


        for(String x : fruit){
            System.out.println(x);
        }






    
    }
    
}
