class Solution {
    public int maxLength(int[] nums) {
        int n = nums.length;
        int maxLen = 2;

        for (int i = 0; i < n; i++) {
            long prod = nums[i];
            int currentGcd = nums[i];
            int currentLcm = nums[i];

            for (int j = i + 1; j < n; j++) {
                prod *= nums[j];
                currentGcd = gcd(currentGcd, nums[j]);
                currentLcm = lcm(currentLcm, nums[j]);

                if (prod == (long) currentLcm * currentGcd) {
                    maxLen = Math.max(maxLen, j - i + 1);
                }

                if (prod > 25200) {
                    break;
                }
            }
        }

        return maxLen;
    }

    private int gcd(int a, int b) {
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }

    private int lcm(int a, int b) {
        return (a / gcd(a, b)) * b;
    }
}