
import java.util.*;

class Solution {
    public ArrayList<Integer> rotation(int n) {
        int[] bit = new int[n + 1];
        int[] ans = new int[n];

        // Initialize Fenwick Tree: all positions are available
        for (int i = 1; i <= n; i++) {
            bit[i] = i & -i;
        }

        int pos = 0;

        for (int k = 1; k <= n; k++) {
            int remaining = n - k + 1;

            // Find the position of the card to remove
            int target = (pos + k) % remaining;

            // Find (target + 1)-th available position
            int idx = 0;
            int rank = target + 1;

            for (int step = Integer.highestOneBit(n);
                 step > 0; step >>= 1) {

                int next = idx + step;

                if (next <= n && bit[next] < rank) {
                    idx = next;
                    rank -= bit[next];
                }
            }

            // Place card k in its original position
            ans[idx] = k;

            // Mark this position as unavailable
            for (int i = idx + 1; i <= n; i += i & -i) {
                bit[i]--;
            }

            // Update circular starting position
            if (remaining > 1) {
                pos = target % (remaining - 1);
            }
        }

        ArrayList<Integer> result = new ArrayList<>();

        for (int x : ans) {
            result.add(x);
        }

        return result;
    }
}
