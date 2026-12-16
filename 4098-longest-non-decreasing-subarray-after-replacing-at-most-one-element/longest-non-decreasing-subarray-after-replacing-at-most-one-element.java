import java.util.Arrays;

class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;
        int[] left = new int[n];
        int[] right = new int[n];
        Arrays.fill(left, 1);
        Arrays.fill(right, 1);
        int maxLen = 1;

        for (int i = 1; i < n; i++) {
            if (nums[i] >= nums[i - 1]) {
                left[i] = left[i - 1] + 1;
                maxLen = Math.max(maxLen, left[i]);
            }
        }

        for (int i = n - 2; i >= 0; i--) {
            if (nums[i] <= nums[i + 1]) {
                right[i] = right[i + 1] + 1;
            }
        }

        for (int i = 0; i < n; i++) {
            int prevRun = (i > 0) ? left[i - 1] : 0;
            int nextRun = (i + 1 < n) ? right[i + 1] : 0;

            if (i > 0 && i + 1 < n && nums[i - 1] > nums[i + 1]) {
                maxLen = Math.max(maxLen, Math.max(prevRun, nextRun) + 1);
            } else {
                maxLen = Math.max(maxLen, prevRun + nextRun + 1);
            }
        }

        return maxLen;
    }
}
