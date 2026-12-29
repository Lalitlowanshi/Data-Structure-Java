
class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {

        int total = 1 << n;

        // Prerequisites of each node
        int[] need = new int[n];

        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];

            need[v] |= (1 << u);
        }

        // DP initialization
        int[] dp = new int[total];
        Arrays.fill(dp, -1);

        dp[0] = 0;

        // Try every possible subset
        for (int mask = 0; mask < total; mask++) {

            if (dp[mask] == -1) {
                continue;
            }

            // Next position (1-based)
            int pos = Integer.bitCount(mask) + 1;

            for (int i = 0; i < n; i++) {

                // Already processed
                if ((mask & (1 << i)) != 0) {
                    continue;
                }

                // Check if all prerequisites are processed
                if ((mask & need[i]) == need[i]) {

                    int newMask = mask | (1 << i);

                    int profit = dp[mask] + score[i] * pos;

                    dp[newMask] = Math.max(
                        dp[newMask],
                        profit
                    );
                }
            }
        }

        return dp[total - 1];
    }
}
