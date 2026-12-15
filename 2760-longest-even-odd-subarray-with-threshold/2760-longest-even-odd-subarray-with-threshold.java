class Solution {
    public int longestAlternatingSubarray(int[] nums, int threshold) {
        int n = nums.length;
        int maxLen = 0;
        int currentLen = 0;

        for (int i = 0; i < n; i++) {
            if (nums[i] <= threshold && ((currentLen == 0 && nums[i] % 2 == 0) || (currentLen > 0 && nums[i] % 2 != nums[i - 1] % 2))) {
                currentLen++;
            } else {
                currentLen = (nums[i] <= threshold && nums[i] % 2 == 0) ? 1 : 0;
            }

            if (currentLen > maxLen) {
                maxLen = currentLen;
            }
        }

        return maxLen;
    }
}