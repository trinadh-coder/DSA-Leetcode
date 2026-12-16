class Solution {
    public int pivotIndex(int[] nums) {
      /*  int n=nums.length;
       int presum[]=new int[n];
       presum[0]=nums[0];
       for(int i=1;i<n;i++){
        presum[i]=presum[i-1]+nums[i];
       }

       int suffsum[]=new int[n];
       suffsum[n-1]=nums[n-1];
       for(int i=n-2;i>=0;i--){
        suffsum[i]=suffsum[i+1]+nums[i];
       }
       for(int i=0;i<n;i++){
       if(presum[i]==suffsum[i]) return i;}

       return -1;
       */

        int totalSum = 0;
        for (int i = 0; i < nums.length; i++) {
            totalSum += nums[i];
        }

        int leftSum = 0;
        for (int i = 0; i < nums.length; i++) {
            int rightSum = totalSum - leftSum - nums[i];
            if (leftSum == rightSum) {
                return i;
            }
            leftSum += nums[i];
        }

        return -1;
    }
}