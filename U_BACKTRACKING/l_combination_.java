import java.util.ArrayList;
import java.util.List;

public class l_combination_{
    public static void main(String[] args) {
        int n  =4;
        int k =2;

        
        List<List<Integer>> ans  =  new ArrayList<>();
        List<Integer> list  =  new ArrayList<>();

        find_combination(null, ans, list, n, k, 1);

        System.out.println(ans);
    }

      public static void find_combination(int nums[] ,List<List<Integer>> ans , List<Integer> list, int n ,int k, int number){
            
            if(list.size()==k){
                ans.add(new ArrayList<>(list));
                return;
            }
             if(number>n){
                return;
            }

            
            
            list.add(number);
            find_combination(nums, ans, list, n, k,number+1);
            list.remove(list.size()-1);

            find_combination(nums, ans, list, n, k, number+1);



        }


      
    
}
