class Solution {
    public int returnToBoundaryCount(int[] nums) {
        int n=nums.length;
       int count=0;
        int prevsum=0;
        for(int i=0;i<n;i++){
            prevsum+=nums[i];
        if(prevsum==0) count++;}
        
        return count;
    }
}