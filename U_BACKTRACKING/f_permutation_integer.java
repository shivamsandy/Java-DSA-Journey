

import java.util.ArrayList;
import java.util.List;

public class f_permutation_integer {
    public static void main(String[] args) {

        int arr[] = {1,2,3};

        int idx  =0;
        

        System.out.println("\npermutation  of integer(array)\n");

        List<List<Integer>> ans  =  new ArrayList<>();

        allPossible_combination(arr, idx, ans);

         System.out.println("size ="+ans.size());

//          int index = 1;
// for (List<Integer> list : ans) {
//     System.out.println("Permutation " + index++ + " → " + list);
// }

    ans.forEach(System.out::println);
       

    }
    static void allPossible_combination(int[] arr,int idx ,List<List<Integer>> ans){
        int n =  arr.length;
        if(idx ==n-1){          // base case
            List<Integer> l  =  new ArrayList<>();
            for(int i=0;i<n;i++){
                l.add(arr[i]);
            }
            ans.add(l);
            return;
        }

        for(int i=idx;i<n;i++){
            swap(i,idx,arr);
            allPossible_combination(arr, idx+1, ans);
            swap(i,idx,arr);
        }




         
    }
    static void swap(int i ,int j, int[] arr){
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
}
