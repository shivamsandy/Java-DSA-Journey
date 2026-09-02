import java.util.ArrayList;

public class _078subset {
    public static void main(String[] args) {

        int arr[] = {1,2,3};
        ArrayList<ArrayList<Integer>> list = new ArrayList<>();

        ArrayList<Integer> element  =  new ArrayList<>();
        int index  =0;

          subsets(arr,index,element,list);

          System.out.println(list);



        
        
    }
    public  static   void subsets(int[] nums,int index,ArrayList<Integer> element ,ArrayList<ArrayList<Integer>> ans) {
        if(index >=nums.length){
            ans.add(element);
                return;
        }
        // Exclude
        subsets(nums, index + 1, new ArrayList<>(element), ans);

        // Include
        ArrayList<Integer> include = new ArrayList<>(element);
        
        include.add(nums[index]);
        subsets(nums, index + 1, include, ans);

    }
    
}
