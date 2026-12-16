class Solution {
    public int findPeakElement(int[] nums) {
        int n=nums.length;
        
        if(n<=1) return 0;
        int peak=0;
        
        for(int i=1;i<n;i++){
            if(nums[i]>nums[peak])  peak=i;
        }
        return peak;
        
    }
}