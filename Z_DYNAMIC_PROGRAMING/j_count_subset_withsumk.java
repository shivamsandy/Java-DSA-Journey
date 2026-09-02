import java.util.Arrays;

public class j_count_subset_withsumk {
    public static void main(String[] args) {
        int arr[] = { 5, 2, 3, 10, 6, 8 };
        int target = 10;
        int index = arr.length - 1;

        System.out.println(counnt_subset(arr, target, index));

        int[][] dp = new int[arr.length][target + 1];

        for (int[] row : dp) {
            Arrays.fill(row, -1);
        }

        System.out.println(memoization(arr, target, index, dp));
         
        









    }

    public static int counnt_subset(int arr[], int target, int index) { // TLE
        if (target == 0) {
            return 1;
        }
        if (index == 0) {
            return (arr[0] == target) ? 1 : 0;
        }
        int pick = 0;
        if (arr[index] <= target) {
            pick = counnt_subset(arr, target - arr[index], index - 1);
        }
        int no_pick = counnt_subset(arr, target, index - 1);

        return pick + no_pick;

    }



    //  ARRAY WHERE ARR[I] >0;

    public static int memoization(int arr[],  int target, int index,int dp[][]) {

        if (target == 0) {
            return 1;
        }
        if (index == 0) {
            return (arr[index] == target) ? 1 : 0;
        }
        if (dp[index][target] != -1) {
            return dp[index][target];
        }

        int pick = 0;

        if (arr[index] <= target) {
            pick = memoization(arr, target - arr[index], index - 1, dp);
        }

        int no_pick = memoization(arr, target, index - 1, dp);

        dp[index][target] = pick + no_pick;

        return dp[index][target];

    }


    // FOR ARRAY INCLUDING 0
    public static int memo(int[] arr, int target, int index, int[][] dp) {

        // Base Case
        if (index == 0) {

            // Both target and element are 0
            if (target == 0 && arr[0] == 0)
                return 2;

            // Either pick arr[0] or don't pick anything
            if (target == 0 || arr[0] == target)
                return 1;

            return 0;
        }

        // Memoization
        if (dp[index][target] != -1)
            return dp[index][target];

        int notPick = memo(arr, target, index - 1, dp);

        int pick = 0;

        if (arr[index] <= target)
            pick = memo(arr, target - arr[index], index - 1, dp);

        dp[index][target] = pick + notPick;

        return dp[index][target];
    }

}
