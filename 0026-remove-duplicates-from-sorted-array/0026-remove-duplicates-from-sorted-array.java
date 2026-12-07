class Solution {
    public int removeDuplicates(int[] nums) {
        HashMap<Integer,Integer> map=new HashMap<>
();
int j=0;
for(int a:nums){
    int count=map.getOrDefault(a,0)+1;
    map.put(a,count);
    if(count==1){
        nums[j]=a;
        j++;    }


}
return j;

   }
   
   
}