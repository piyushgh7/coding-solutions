# Graph is Tree or Not

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given an undirected graph with **V** vertices numbered from **0** to **V - 1** and an edge list **edges[][]**, where each edge is represented as [u, v], indicating an edge between vertices u and v, check whether the graph is a tree.

Return true if the graph is a tree; otherwise, return false.

 **Note:** The input graph can have self-loops and multiple edges.

 **Examples:** 

```
Input: V = 4, edges = [[0, 1], [0, 2], [1, 2], [2, 3]]
 
Output: false
Explanation: The graph contains a cycle, therefore it is not a tree.

``` ```
Input: V = 4, edges = [[0, 1], [1, 2], [2, 3]]
 
Output: true
Explanation: Every node is connected and the graph has no cycles, so it is a tree.

```

## Solution

**Language:** Java  
**Runtime:** 0.53 s  
**Memory:** N/A  
**Submitted:** 2026-12-17T07:02:34.252Z  

```java

class Solution {
    public boolean isTree(int V, int[][] edges) {

        // A tree must have exactly V-1 edges
        if (edges.length != V - 1) {
            return false;
        }

        // Build adjacency list
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();

        for (int i = 0; i < V; i++) {
            adj.add(new ArrayList<>());
        }

        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];

            adj.get(u).add(v);
            adj.get(v).add(u);
        }

        boolean[] visited = new boolean[V];

        // Start DFS from vertex 0
        dfs(0, adj, visited);

        // Check whether every vertex is visited
        for (int i = 0; i < V; i++) {
            if (!visited[i]) {
                return false;
            }
        }

        return true;
    }

    void dfs(int node, ArrayList<ArrayList<Integer>> adj,
             boolean[] visited) {

        visited[node] = true;

        for (int neighbour : adj.get(node)) {
            if (!visited[neighbour]) {
                dfs(neighbour, adj, visited);
            }
        }
    }
}

```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/is-it-a-tree/1)