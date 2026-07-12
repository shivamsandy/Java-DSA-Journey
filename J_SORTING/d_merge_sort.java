import java.util.Scanner;

public class d_merge_sort {
    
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

    static void merge_sort(int arr[] ,int l,int r){
        if(l>=r) return;
        int mid  =(l+r)/2;
        merge_sort(arr, l, mid);
        merge_sort(arr, mid+1,r);

        merge(arr,l,mid,r);

    }
    static void merge(int arr[],int l,int mid,int r){
        int n1 = mid-l+1;
        int n2 =r-mid;

        int left[] = new int [n1];
        int right[] = new int[n2];
        int i,j,k;
        for(i=0;i<n1;i++) left[i]=arr[l+i];
        for(j=0;j<n2;j++) right[j]=arr[mid+1+j];

        i=0;
        j=0;
        k=l;
        while(i<n1 &&j<n2){
            if(left[i]<right[j])
            arr[k++] =left[i++];
        else
            arr[k++]= right[j++];
        }
        while(i<n1){
            arr[k++] = left[i++];
        }
        while(j<n2){
            arr[k++]=right[j++];
        }

    }
    public static void main(String[] args) {
       

        
        Scanner sc  = new Scanner(System.in);
        
        System.out.println("\nmerge sort  ");
        System.out.println();
        System.out.print("enter size  : ");
        int n =sc.nextInt();
        int arr[] = new int[n];
        taking_input(arr, sc);
        System.out.println("array before sorting ");
        print_array(arr);

        merge_sort(arr,0,n-1);

        System.out.println("\narray after sorting ");
        print_array(arr);   
        sc.close();

    }    



}
