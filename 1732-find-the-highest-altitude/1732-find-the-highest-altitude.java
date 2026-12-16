class Solution {
    public int largestAltitude(int[] gain) {
        int n=gain.length;
        int alt=0;
        int prevsum=0;
        for(int i=0;i<n;i++){
            prevsum+=gain[i];
            alt=Math.max(alt,prevsum);
        }
        return alt;
        
    }
}