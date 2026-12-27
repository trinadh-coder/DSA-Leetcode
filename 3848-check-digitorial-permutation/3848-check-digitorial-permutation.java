class Solution {
    private static final int[] FACT = {
        1, 1, 2, 6, 24, 120, 720, 5040, 40320, 362880
    };

    public boolean isDigitorialPermutation(int n) {
        int sum = 0;
        int[] freq = new int[10];

        for (int x = n; x > 0; x /= 10) {
            int d = x % 10;
            sum += FACT[d];
            freq[d]++;
        }

        if (sum == 0) {
            return false;
        }

        for (int x = sum; x > 0; x /= 10) {
            freq[x % 10]--;
        }

        for (int count : freq) {
            if (count != 0) {
                return false;
            }
        }
        return true;
    }
}