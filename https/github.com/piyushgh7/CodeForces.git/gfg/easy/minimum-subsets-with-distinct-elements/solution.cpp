
class Solution {
public:
    int minSubsets(vector<int>& arr) {
        unordered_map<int, int> freq;

        int ans = 0;

        for (int x : arr) {
            freq[x]++;
            ans = max(ans, freq[x]);
        }

        return ans;
    }
};
