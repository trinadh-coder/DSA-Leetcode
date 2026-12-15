class Solution {
    public String reverseVowels(String s) {
        char[] c=s.toCharArray();
        int l=0,r=c.length-1;
        String v="aeiouAEIOU";
        while(l<r){
            if(v.indexOf(c[l])!=-1 && v.indexOf(c[r])!=-1){
                char temp=c[l];
                c[l]=c[r];
                c[r]=temp;
                l++;
                r--;
            }
            else if(v.indexOf(c[l])==-1){
                l++;
            }
            else if(v.indexOf(c[r])==-1) r--;
            else {l++;
            r--;}
        }
        String ans=new String(c);
        return ans;
    }
}