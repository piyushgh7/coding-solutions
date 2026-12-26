class Solution {
    public int[] bitonicArray(int n, int l, int r) {
        int d = r - l;

        if (n > 2 * d + 1) {
            return new int[]{-1};
        }

        int[] ans = new int[n];

        int peak = Math.max(1, n - 1 - d);

        for (int i = 0; i < peak; i++) {
            ans[i] = r - peak + i;
        }

        ans[peak] = r;

        for (int i = peak + 1; i < n; i++) {
            ans[i] = r - (i - peak);
        }

        return ans;
    }
}