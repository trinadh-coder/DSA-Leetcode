class Solution {
    public int countGoodSubstrings(String s) {
        char[] arr=s.toCharArray();
        int n=arr.length;
        int count=0;
        
            for(int i=0;i<n-2;i++){
                char a=arr[i];
                char b=arr[i+1];
                char c=arr[i+2];
                if(a!=b && b!=c && c!=a) count++;
            }
        
        return count;
    }
}