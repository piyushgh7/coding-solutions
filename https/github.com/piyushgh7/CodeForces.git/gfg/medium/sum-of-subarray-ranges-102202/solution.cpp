
class Solution {
public:
    int subarrayRanges(vector<int>& arr) {
        int n = arr.size();

        long long sumMax = 0, sumMin = 0;
        stack<int> st;

        // Sum of subarray maximums
        for (int i = 0; i <= n; i++) {
            while (!st.empty() &&
                   (i == n || arr[st.top()] < arr[i])) {
                int mid = st.top();
                st.pop();

                int left = st.empty() ? -1 : st.top();
                int right = i;

                sumMax += 1LL * arr[mid] *
                          (mid - left) * (right - mid);
            }
            st.push(i);
        }

        while (!st.empty()) st.pop();

        // Sum of subarray minimums
        for (int i = 0; i <= n; i++) {
            while (!st.empty() &&
                   (i == n || arr[st.top()] > arr[i])) {
                int mid = st.top();
                st.pop();

                int left = st.empty() ? -1 : st.top();
                int right = i;

                sumMin += 1LL * arr[mid] *
                          (mid - left) * (right - mid);
            }
            st.push(i);
        }

        return (int)(sumMax - sumMin);
    }
};
