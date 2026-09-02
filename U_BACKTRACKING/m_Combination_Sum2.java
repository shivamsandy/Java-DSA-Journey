import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class m_Combination_Sum2 {
    public static void main(String[] args) {
        int candidates[] = { 1,2,2,2,5};
        int target = 5;

        Arrays.sort(candidates);

        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> list = new ArrayList<>();

        find_combination(candidates, ans, list, target, 0);

        System.out.println(ans);

    }

    public static void find_combination(int[] nums, List<List<Integer>> ans, List<Integer> list, int target,
            int index) {

        if (target == 0) {
            ans.add(new ArrayList<>(list));
            return;

        }
        if (target < 0)
            return;

        for (int i = index; i < nums.length; i++) {

            if (i > index && nums[i] == nums[i - 1])
                continue;

            list.add(nums[i]);
            find_combination(nums, ans, list, target - nums[i], i + 1);

            list.remove(list.size() - 1);
        }

    }

}
