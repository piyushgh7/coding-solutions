
class Solution {
    public int minDecreasingSub(ArrayList<Integer> arr) {
        int n = arr.size();
        int[] tails = new int[n];
        int len = 0;

        for (int x : arr) {
            int low = 0, high = len;

            // Find the first element greater than x
            while (low < high) {
                int mid = low + (high - low) / 2;

                if (tails[mid] <= x) {
                    low = mid + 1;
                } else {
                    high = mid;
                }
            }

            tails[low] = x;

            if (low == len) {
                len++;
            }
        }

        return len;
    }
}
