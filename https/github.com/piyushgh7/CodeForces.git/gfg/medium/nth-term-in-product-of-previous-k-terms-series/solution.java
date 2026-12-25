
class Solution {

    static final long MOD = 1000000007L;

    static long power(long a, long b) {
        long result = 1;

        while (b > 0) {
            if ((b & 1) == 1) {
                result = (result * a) % MOD;
            }

            a = (a * a) % MOD;
            b >>= 1;
        }

        return result;
    }

    static int findNthTerm(int n, int[] arr) {

        int k = arr.length;
        long[] dp = new long[n + 1];

        long product = 1;

        for (int i = 0; i < k; i++) {
            dp[i] = arr[i];
            product = (product * arr[i]) % MOD;
        }

        for (int i = k; i <= n; i++) {

            dp[i] = product;

            long inverse = power(dp[i - k], MOD - 2);

            product = (product * inverse) % MOD;
            product = (product * dp[i]) % MOD;
        }

        return (int) dp[n];
    }
}
