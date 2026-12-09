class Solution {
    public int findMaxLength(int[] nums) {
        int sum=0,length=0;
        Map<Integer, Integer> map = new HashMap<>();
        map.put(0,-1);
        int idx=0;
        for(int i:nums){
            sum+=(i==0)? -1:1;
            if(map.containsKey(sum)) length=Math.max(length,idx-map.get(sum));
            else map.put(sum,idx);
        idx++;}
        return length;
        
    }
}