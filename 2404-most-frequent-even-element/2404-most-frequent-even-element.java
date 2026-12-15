class Solution {
    public int mostFrequentEven(int[] nums) {
        Map<Integer,Integer> freq=new HashMap<>();
        int n=nums.length;
        int max=0;
        int ans=-1;
        for(int i=0;i<n;i++){
            if(nums[i]%2==0){
                int count=freq.getOrDefault(nums[i],0)+1;
                freq.put(nums[i],count);
            if(count>max || count==max && nums[i]<ans){
                max=count;
                ans=nums[i];
            }

            }
        }
        return ans;
        
    }
}