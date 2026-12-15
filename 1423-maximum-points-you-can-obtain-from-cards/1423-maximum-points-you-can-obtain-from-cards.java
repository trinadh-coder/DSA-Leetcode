class Solution {
    public int maxScore(int[] cardPoints, int k) {
        int n=cardPoints.length;
        int ls=0,rs=n-1;
        int rsum=0;
        for(int i=0;i<=k-1;i++){
            ls+=cardPoints[i];
        }
        int maxsum=ls;
        for(int i=k-1;i>=0;i--){
            ls-=cardPoints[i];
            rsum+=cardPoints[rs];
            rs--;
            maxsum=Math.max(maxsum,ls+rsum);
        }
    return maxsum;
    }
}