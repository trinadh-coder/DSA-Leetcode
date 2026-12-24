class Solution {
    public int alternateDigitSum(int n) {
        int count = 0;
        int sum = 0;
        int sign = 1;

        while (n > 0) {
            int digit = n % 10;
            sum += sign * digit;
            sign = -sign;
            count++;
            n /= 10;
        }

        return (count % 2 == 0) ? -sum : sum;
    }
}