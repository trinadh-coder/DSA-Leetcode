class Solution {
    private static final int MOD = 1_000_000_007;
    public int numPrimeArrangements(int n) {
        int p=0,np=0;
        for(int i=1;i<=n;i++){
            if(isPrime(i)) p++;
            else np++;
        }
        long ans= fact(p)*fact(np)%MOD;
        return (int)ans;
        
    }
    static boolean isPrime(int n){
        if(n<=1) return false;
        for(int i=2;i<n;i++){
            if(n%i==0) return false;
        }
        return true;
    }

    static long fact(int n){
        long f=1L;
        for(int i=n;i>=1;i--){
            f=(f*i)%MOD;
        }
        return f;
    }
}