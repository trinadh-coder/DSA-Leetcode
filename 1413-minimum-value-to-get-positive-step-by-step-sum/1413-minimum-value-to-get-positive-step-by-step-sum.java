class Solution {
    public int minStartValue(int[] nums) {
        int currSum = 0;
        int minPrefix = 0;

        for (int num : nums) {
            currSum += num;
            if (currSum < minPrefix) {
                minPrefix = currSum;
            }
        }

        return Math.max(1, 1 - minPrefix);
    }
}