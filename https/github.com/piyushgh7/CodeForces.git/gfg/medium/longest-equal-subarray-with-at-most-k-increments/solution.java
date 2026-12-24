import java.util.*;

class Solution {
    public int longestEqualK(int[] arr, int k) {
        int n = arr.length;
        Deque<Integer> dq = new ArrayDeque<>();

        int left = 0;
        int ans = 0;
        long sum = 0;

        for (int right = 0; right < n; right++) {

            sum += arr[right];

            while (!dq.isEmpty() && arr[dq.peekLast()] <= arr[right]) {
                dq.pollLast();
            }
            dq.offerLast(right);

            while ((long) arr[dq.peekFirst()] * (right - left + 1) - sum > k) {
                sum -= arr[left];

                if (dq.peekFirst() == left) {
                    dq.pollFirst();
                }

                left++;
            }

            ans = Math.max(ans, right - left + 1);
        }

        return ans;
    }
}