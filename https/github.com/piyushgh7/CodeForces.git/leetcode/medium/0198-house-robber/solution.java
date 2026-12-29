class Solution {
    public int rob(int[] nums) {
        int n = nums.length;
        int[] dp = new int[n];

        if (n == 1) return nums[0];

        int prev2 = nums[0];
        int prev = Math.max(nums[0], nums[1]);

        for (int i = 2; i < n; i++) {
            int loot = nums[i] + prev2;
            int noloot = prev;
            prev2 = prev;
            prev = Math.max(loot, noloot);

        }
        return prev;

    }
}