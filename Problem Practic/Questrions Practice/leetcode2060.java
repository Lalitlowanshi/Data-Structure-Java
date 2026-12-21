
class Solution {

    Boolean[][][] dp;
    int OFFSET = 1000;

    public boolean possiblyEquals(String s1, String s2) {

        dp = new Boolean[s1.length() + 1]
                         [s2.length() + 1][2001];

        return dfs(s1, s2, 0, 0, 0);
    }

    private boolean dfs(String s1, String s2,
                        int i, int j, int diff) {

        if (i == s1.length() && j == s2.length()) {
            return diff == 0;
        }

        if (dp[i][j][diff + OFFSET] != null) {
            return dp[i][j][diff + OFFSET];
        }

        boolean ans = false;

        // Parse numbers from s1
        int num = 0;

        for (int k = i; k < s1.length() &&
             Character.isDigit(s1.charAt(k)); k++) {

            num = num * 10 + s1.charAt(k) - '0';

            if (dfs(s1, s2, k + 1, j, diff + num)) {
                return dp[i][j][diff + OFFSET] = true;
            }
        }

        // Parse numbers from s2
        num = 0;

        for (int k = j; k < s2.length() &&
             Character.isDigit(s2.charAt(k)); k++) {

            num = num * 10 + s2.charAt(k) - '0';

            if (dfs(s1, s2, i, k + 1, diff - num)) {
                return dp[i][j][diff + OFFSET] = true;
            }
        }

        // Both sides have extra wildcard characters
        if (diff > 0) {

            if (j < s2.length() &&
                !Character.isDigit(s2.charAt(j))) {

                if (dfs(s1, s2, i, j + 1, diff - 1)) {
                    return dp[i][j][diff + OFFSET] = true;
                }
            }

        } else if (diff < 0) {

            if (i < s1.length() &&
                !Character.isDigit(s1.charAt(i))) {

                if (dfs(s1, s2, i + 1, j, diff + 1)) {
                    return dp[i][j][diff + OFFSET] = true;
                }
            }

        } else {

            // Both characters must match
            if (i < s1.length() && j < s2.length() &&
                !Character.isDigit(s1.charAt(i)) &&
                !Character.isDigit(s2.charAt(j)) &&
                s1.charAt(i) == s2.charAt(j)) {

                if (dfs(s1, s2, i + 1, j + 1, 0)) {
                    return dp[i][j][diff + OFFSET] = true;
                }
            }
        }

        return dp[i][j][diff + OFFSET] = false;
    }
}
