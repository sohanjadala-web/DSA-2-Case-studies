import java.util.*;

public class KnapSack {

    static List<Integer> knapsack01(int[] weights, int[] values, int W) {
        int n = weights.length;
        int[][] dp = new int[n + 1][W + 1];

        // Build DP table
        for (int i = 1; i <= n; i++) {
            for (int w = 0; w <= W; w++) {

                // Skip item
                dp[i][w] = dp[i - 1][w];

                // Take item if possible
                if (weights[i - 1] <= w) {
                    dp[i][w] = Math.max(
                        dp[i][w],
                        dp[i - 1][w - weights[i - 1]] + values[i - 1]
                    );
                }
            }
        }

        // Backtracking to find selected items
        List<Integer> chosen = new ArrayList<>();
        int w = W;

        for (int i = n; i >= 1; i--) {
            if (dp[i][w] != dp[i - 1][w]) {
                chosen.add(i); // 1-based index
                w -= weights[i - 1];
            }
        }

        Collections.reverse(chosen);
        return chosen;
    }

    public static void main(String[] args) {
        int[] weights = {2, 3, 4, 5};
        int[] values = {3, 4, 5, 6};
        int W = 5;

        List<Integer> result = knapsack01(weights, values, W);

        System.out.println("Selected item indices: " + result);
    }
}
