
class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {

        int n = nums.length;

        long[] prefixNums = new long[n + 1];
        long[] prefixCost = new long[n + 1];

        // Step 1: Calculate prefix sums
        for (int i = 0; i < n; i++) {
            prefixNums[i + 1] = prefixNums[i] + nums[i];
            prefixCost[i + 1] = prefixCost[i] + cost[i];
        }

        // Step 2: DP array
        long[] dp = new long[n + 1];

        Arrays.fill(dp, Long.MAX_VALUE);

        dp[n] = 0;

        // Step 3: Bottom-up DP
        for (int i = n - 1; i >= 0; i--) {

            for (int j = i; j < n; j++) {

                long subarrayCost =
                    prefixNums[j + 1] *
                    (prefixCost[j + 1] - prefixCost[i]);

                long extraCost =
                    (long) k * (prefixCost[n] - prefixCost[i]);

                long total =
                    subarrayCost + extraCost + dp[j + 1];

                dp[i] = Math.min(dp[i], total);
            }
        }

        return dp[0];
    }
}
