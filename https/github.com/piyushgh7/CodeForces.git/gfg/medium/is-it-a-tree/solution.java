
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
