
class Solution {
    public int countSubarrays(int[] arr, int l, int r) {
        return count(arr, r) - count(arr, l - 1);
    }

    private int count(int[] arr, int k) {
        int ans = 0;
        int len = 0;

        for (int num : arr) {
            if (num <= k) {
                len++;
                ans += len;
            } else {
                len = 0;
            }
        }

        return ans;
    }
}
