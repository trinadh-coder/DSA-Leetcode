import java.util.HashMap;
import java.util.Map;

class Solution {
    public long maximumSubarraySum(int[] nums, int k) {
        Map<Integer, Integer> freq = new HashMap<>();
        long sum = 0;
        long maxSum = 0;

        for (int i = 0; i < nums.length; i++) {
            sum += nums[i];
            freq.put(nums[i], freq.getOrDefault(nums[i], 0) + 1);

            if (i >= k) {
                int leftVal = nums[i - k];
                sum -= leftVal;
                int leftCount = freq.get(leftVal) - 1;
                if (leftCount == 0) {
                    freq.remove(leftVal);
                } else {
                    freq.put(leftVal, leftCount);
                }
            }

            if (i >= k - 1 && freq.size() == k) {
                maxSum = Math.max(maxSum, sum);
            }
        }

        return maxSum;
    }
}