import java.util.HashMap;

class Solution {
    public int removeDuplicates(int[] nums) {
        if (nums.length == 0) return 0;

        HashMap<Integer, Boolean> seen = new HashMap<>();
        int k = 0;

        for (int num : nums) {
            if (!seen.containsKey(num)) {
                seen.put(num, true);
                nums[k] = num;
                k++;
            }
        }
        return k;
    }
}