# Split into Sorted Subsequences

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given an **arr** [] of integers, partition the array into the minimum number of subsequences such that every subsequence is strictly decreasing. Return the minimum number of subsequences required.

 **Examples:** 

```
Input: arr[] = [3, 5, 1, 2]
Output: 2
Explanation: We partition the array into two strictly decreasing subsequences: [3, 1] and [5, 2].

``` ```
Input: arr[] = [3, 3, 3]
Output: 3
Explanation: Since the subsequences must be strictly decreasing, no two equal elements can belong to the same subsequence. Therefore, three subsequences are required: [3], [3] and [3].

```

## Solution

**Language:** Java  
**Runtime:** 0.62 s  
**Memory:** N/A  
**Submitted:** 2027-01-01T11:17:23.774Z  

```java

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

```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/split-into-subsequences/1)