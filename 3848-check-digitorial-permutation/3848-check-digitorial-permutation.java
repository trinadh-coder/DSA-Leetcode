

class Solution {
    public boolean isDigitorialPermutation(int n) {
        int[] fact = {1, 1, 2, 6, 24, 120, 720, 5040, 40320, 362880};
        String s = String.valueOf(n);

        int sum = 0;
        for (char c : s.toCharArray()) {
            sum += fact[c - '0'];
        }

        char[] a = s.toCharArray();
        char[] b = String.valueOf(sum).toCharArray();
        Arrays.sort(a);
        Arrays.sort(b);

        return Arrays.equals(a, b);
    }
}