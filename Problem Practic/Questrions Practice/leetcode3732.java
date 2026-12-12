
import java.util.Arrays;

class Solution {
    public long maxProduct(int[] nums) {

        Arrays.sort(nums);

        int n = nums.length;

        long a = nums[0];
        long b = nums[1];

        long c = nums[n - 2];
        long d = nums[n - 1];

        long x = 100000;

        long p1 = a * b * x;
        long p2 = c * d * x;
        long p3 = -a * d * x;

        return Math.max(p1, Math.max(p2, p3));
    }
}
