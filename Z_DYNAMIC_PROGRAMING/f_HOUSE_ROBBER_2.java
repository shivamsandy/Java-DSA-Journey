import java.util.Arrays;

public class f_HOUSE_ROBBER_2 {

    public static void main(String[] args) {

        int arr[] = {1, 2, 3, 1};

        int n = arr.length;

        // Only one house
        if (n == 1) {
            System.out.println(arr[0]);
            return;
        }

        // Exclude last house
        int arr1[] = Arrays.copyOfRange(arr, 0, n - 1);  // breake the circular array into two array

        // Exclude first house
        int arr2[] = Arrays.copyOfRange(arr, 1, n);

        int dp1[] = new int[arr1.length];
        int dp2[] = new int[arr2.length];

        Arrays.fill(dp1, -1);
        Arrays.fill(dp2, -1);

        int first = HOUSE_robber_1(arr1, dp1, arr1.length - 1);
        int second = HOUSE_robber_1(arr2, dp2, arr2.length - 1);

        System.out.println(Math.max(first, second));
    }


    public static int HOUSE_robber_1(int arr[], int dp[], int index) {

        if (index == 0) {
            dp[index] = arr[0];
            return arr[0];
        }

        if (index < 0) {
            return 0;
        }
 
        if (dp[index] != -1) {
            return dp[index];
        }

        int pick = arr[index]
                + HOUSE_robber_1(arr, dp, index - 2);

        int no_pick = HOUSE_robber_1(arr, dp, index - 1);

        dp[index] = Math.max(pick, no_pick);

        return dp[index];
    }
}