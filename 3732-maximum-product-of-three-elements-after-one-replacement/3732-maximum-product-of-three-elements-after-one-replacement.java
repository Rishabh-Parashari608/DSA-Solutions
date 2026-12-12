
import java.util.*;

class Solution {
    public long maxProduct(int[] nums) {
        Arrays.sort(nums);

        int n = nums.length;
        long limit = 100000L;

        long ans = 0;

        ans = Math.max(ans, limit * nums[0] * nums[1]);
        ans = Math.max(ans, limit * nums[n - 1] * nums[n - 2]);
        ans = Math.max(ans, limit * nums[0] * nums[n - 1]);

        ans = Math.max(ans, -limit * nums[0] * nums[1]);
        ans = Math.max(ans, -limit * nums[n - 1] * nums[n - 2]);
        ans = Math.max(ans, -limit * nums[0] * nums[n - 1]);

        if (n >= 4) {
            ans = Math.max(ans,
                    (long) nums[n - 1] * nums[n - 2] * nums[n - 3]);

            ans = Math.max(ans,
                    (long) nums[0] * nums[1] * nums[n - 1]);
        }

        return ans;
    }
}
