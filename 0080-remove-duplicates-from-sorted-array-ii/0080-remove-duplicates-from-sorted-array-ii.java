class Solution {
    public int removeDuplicates(int[] nums) {
        int n = nums.length;
        if (n <= 2) {
            return n;
        }

        int k = 2;
        for (int r = 2; r < n; r++) {
            if (nums[r] != nums[k - 2]) {
                nums[k] = nums[r];
                k++;
            }
        }

        return k;
    }
}