
class Solution {
    public int isEulerCircuit(ArrayList<ArrayList<Integer>> adj) {
        int n = adj.size();
        int odd = 0;
        boolean[] visited = new boolean[n];

        for (int i = 0; i < n; i++) {
            if (adj.get(i).size() % 2 != 0) {
                odd++;
            }
        }

        int start = -1;

        for (int i = 0; i < n; i++) {
            if (adj.get(i).size() > 0) {
                start = i;
                break;
            }
        }

        if (start == -1) return 2;

        dfs(start, adj, visited);

        for (int i = 0; i < n; i++) {
            if (adj.get(i).size() > 0 && !visited[i]) {
                return 0;
            }
        }

        if (odd == 0) return 2;
        if (odd == 2) return 1;

        return 0;
    }

    private void dfs(int node, ArrayList<ArrayList<Integer>> adj, boolean[] visited) {
        visited[node] = true;

        for (int neighbor : adj.get(node)) {
            if (!visited[neighbor]) {
                dfs(neighbor, adj, visited);
            }
        }
    }
}
