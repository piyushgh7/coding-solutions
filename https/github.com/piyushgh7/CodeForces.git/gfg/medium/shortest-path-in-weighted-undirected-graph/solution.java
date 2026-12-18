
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
