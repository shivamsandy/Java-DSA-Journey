// package J_SORTING;

/* bast case --- O(nlogn)
* average case  ---  O(nlogn)
 *  worst case --- O(n2)
 * 
 * Quick Sort is a divide and conquer sorting algorithm with an average time complexity of O(n log n).

Algorithm Steps :_____


Choose a Pivot – Select an element as the pivot (commonly first, last, random, or median).
Partitioning – Rearrange elements so that:
Elements smaller than the pivot are on the left.
Elements greater than the pivot are on the right.
Recursively Apply – Repeat the process on the left and right subarrays until fully sorted.
Time Complexity



 */

import java.util.Scanner;

public class m_quick_sort {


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

    static void swap(int arr[] ,int x,int y ){
        int temp  = arr[x];
        arr[x] = arr[y];
        arr[y] = temp;
    }



    static int partition(int arr[] ,int st,int end){ 
        int pivot = arr[st];
        int count  =0;
        for(int  i= st+1;i<=end;i++){
            if(arr[i] <= pivot) count++;

        }
        int pivot_indx = st + count ;
        swap(arr,st,pivot_indx);

        
        int i =st;
        int j =  end;

        while(i<pivot_indx && j >pivot_indx){
            while(arr[i] <=pivot) i++;
            while(arr[j] >= pivot) j--;

            if(i < pivot_indx && j > pivot_indx){
               swap(arr,i, j);
                i++;
                j--; 
            }

        }

        return pivot_indx;
    } 

    static void quick_sort(int arr[],int st,int end){
        if(st>=end) return;
        int pivot  = partition(arr,st,end);
        quick_sort(arr, st, pivot-1);
        quick_sort(arr, pivot+1, end);



    }
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        System.out.println("\n\n quick_sort\n");

        System.out.print("size  :  ");
        int x  =  sc.nextInt();
        int arr[] =  new int[x];
        

        taking_input(arr,sc);

        quick_sort(arr, 0, arr.length-1);

        print_array(arr);
        sc.close();






    }



    
}
