
    //     int n=nums.length,i,j;
    //     for(i=0;i<n-1;i++){
    //         for(j=i+1;j<n;j++){
    //             if(nums[i]+nums[j]==target){
    //                 return new int[]{i,j};
    //             }
    //         }
    //     }
    //     return new int[]{};

    import java.util.Arrays;

class Solution {
    public int[] twoSum(int[] nums, int target) {
        int[] sorted = nums.clone();
        Arrays.sort(sorted);

        int l = 0, r = sorted.length - 1;
        while (l < r) {
            int sum = sorted[l] + sorted[r];
            if (sum == target) break;
            else if (sum > target) r--;
            else l++;
        }

        int[] ans = new int[2];
        int k = 0;

        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == sorted[l] || nums[i] == sorted[r]) {
                ans[k++] = i;
                if (k == 2) break;
            }
        }

        return ans;
    }
}
    