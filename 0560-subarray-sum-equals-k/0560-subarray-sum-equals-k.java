class Solution {
    public int subarraySum(int[] nums, int k) {
        HashMap<Integer,Integer> map=new HashMap<>();
        map.put(0,1);
        int ps=0,count=0;
        for(int n:nums){
            ps+=n;
            int t=ps-k;
            if(map.containsKey(t)){
                count+=map.get(t);
            }
            map.put(ps,map.getOrDefault(ps,0)+1);
        }
        return count;
    }
}