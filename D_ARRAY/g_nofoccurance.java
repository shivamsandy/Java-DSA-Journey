import java.util.Scanner;

public class g_nofoccurance {

    static int countoccurrence(int arr[],int search){
        int count = 0;
        for(int i=0;i<arr.length ;i++){
            if(arr[i] == search){
                count++;
            }
        }
        if (count== 0){
            System.out.println("element not found\n");
        }
    return count;
    }
static int last_occurence(int arr[] ,int  last_Search){
    int last_occurence =  -1;
    for(int i= 0;i<arr.length ;i++){
        if(arr[i] == last_Search){
            last_occurence = i;
        }
    }
    return last_occurence+1;
}

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("\n count the number of occurrences of a particular element x\n\n___");
        int n;
        System.out.println("enter size of array");
        n = sc.nextInt();
        int arr[] = new int [n];
        System.out.println("\n enter elements in array\n ");
        for(int i=0;i<arr.length;i++){
            arr[i] = sc.nextInt();
        }

        System.out.println("\nyour array __\n");
        for(int x : arr){
            System.out.println(x);
        }


        int search;
        System.out.print("search = ");
        search =  sc.nextInt();


        System.out.println("\ncount  = "+countoccurrence(arr, search));
        System.out.println();

        System.out.print("last occurance of search is in position =   ");

        System.out.println(last_occurence(arr, search));

    }
    
}
