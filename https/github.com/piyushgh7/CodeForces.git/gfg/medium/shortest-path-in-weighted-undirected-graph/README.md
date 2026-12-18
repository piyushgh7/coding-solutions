# Shortest Path from Source to Destination

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given an undirected weighted graph with **V** vertices numbered from **1** to **V**, represented by an adjacency list **adj[][][]**, where adj[u] contains pairs [v, w] representing an undirected edge between vertices **u** and **v** with weight **w**.

You are also given two vertices **src** and **dest**. Find the shortest path from src to dest.

- If multiple shortest paths exist with the same total weight, return the one whose sequence of vertices is lexicographically smallest.
- If no path exists between src and dest, return {-1}.

 **Note:** The graph contains only positive-weighted edges, and the adjacency list follows 1-based indexing.

 **Examples:** 

```
Input: adj[][][] = [[[2, 2], [4, 1]], [[1, 2], [5, 5], [3, 4]], [[2, 4], [4, 3], [5, 1]], [[1, 1], [3, 3]], [[2, 5], [3, 1]]], src = 1, dest = 5
Output: [1, 4, 3, 5]
Explanation: The shortest path from vertex 1 to vertex 5 is 1 -> 4 -> 3 -> 5 with a total weight of 5.

``` ```
Input: adj[][][] = [[[2, 1], [3, 1]], [[1, 1], [4, 1], [5, 2]], [[1, 1], [4, 1]], [[2, 1], [3, 1], [6, 1]], [[2, 2], [6, 1]], [[4, 1], [5, 1]]], src = 1, dest = 6
Output: [1, 2, 4, 6]
Explanation: There are two shortest paths from 1 to 6 with total weight 3: 1 -> 2 -> 4 -> 6 and 1 -> 3 -> 4 -> 6. 
Since [1, 2, 4, 6] is lexicographically smaller, it is returned.

``` ```
Input: adj[][][] = [[[2, 4]], [[1, 4], [3, 2]], [[2, 2]], [[5, 1]], [[4, 1]]], src = 1, dest = 5
Output: [-1]
Explanation: Since there is no path between vertices 1 and 5, so return [-1].

```

## Solution

**Language:** Java  
**Runtime:** 0.73 s  
**Memory:** N/A  
**Submitted:** 2026-12-18T08:42:19.285Z  

```java

import java.util.*;

class Solution {

    private long[] dijkstra(
        ArrayList<ArrayList<ArrayList<Integer>>> adj,
        int src) {

        int V = adj.size();
        long[] dist = new long[V + 1];

        Arrays.fill(dist, Long.MAX_VALUE);

        PriorityQueue<long[]> pq = new PriorityQueue<>(
            (a, b) -> Long.compare(a[0], b[0])
        );

        dist[src] = 0;
        pq.offer(new long[]{0, src});

        while (!pq.isEmpty()) {

            long[] curr = pq.poll();

            long d = curr[0];
            int u = (int) curr[1];

            if (d != dist[u]) continue;

            for (ArrayList<Integer> edge : adj.get(u - 1)) {

                int v = edge.get(0);
                int w = edge.get(1);

                if (d + w < dist[v]) {

                    dist[v] = d + w;
                    pq.offer(new long[]{dist[v], v});
                }
            }
        }

        return dist;
    }

    public ArrayList<Integer> shortestPath(
        ArrayList<ArrayList<ArrayList<Integer>>> adj,
        int src, int dest) {

        long[] fromSrc = dijkstra(adj, src);

        ArrayList<Integer> ans = new ArrayList<>();

        if (fromSrc[dest] == Long.MAX_VALUE) {
            ans.add(-1);
            return ans;
        }

        long[] toDest = dijkstra(adj, dest);

        long shortest = fromSrc[dest];

        int current = src;
        ans.add(current);

        while (current != dest) {

            int next = Integer.MAX_VALUE;

            for (ArrayList<Integer> edge : adj.get(current - 1)) {

                int v = edge.get(0);
                int w = edge.get(1);

                if (fromSrc[current] + w + toDest[v] == shortest) {
                    next = Math.min(next, v);
                }
            }

            if (next == Integer.MAX_VALUE) {
                ans.clear();
                ans.add(-1);
                return ans;
            }

            current = next;
            ans.add(current);
        }

        return ans;
    }
}

```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/shortest-path-in-weighted-undirected-graph/1)