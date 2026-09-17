import java.util.*;

class Solution {
    public static int minimumEdgeReversal(
            int[][] edges, int n, int src, int dst) {

        ArrayList<int[]>[] adj = new ArrayList[n + 1];

        for (int i = 1; i <= n; i++) {
            adj[i] = new ArrayList<int[]>();
        }

        int m = edges.length;

        for (int i = 0; i < m; i++) {
            int u = edges[i][0];
            int v = edges[i][1];

            // Original direction: cost 0
            adj[u].add(new int[]{v, 0});

            // Reverse direction: cost 1
            adj[v].add(new int[]{u, 1});
        }

        int[] dist = new int[n + 1];
        Arrays.fill(dist, Integer.MAX_VALUE);

        Deque<int[]> dq = new ArrayDeque<int[]>();

        dist[src] = 0;
        dq.addFirst(new int[]{src, 0});

        while (!dq.isEmpty()) {
            int[] curr = dq.pollFirst();

            int u = curr[0];
            int cost = curr[1];

            if (cost != dist[u]) {
                continue;
            }

            if (u == dst) {
                return cost;
            }

            for (int[] edge : adj[u]) {
                int v = edge[0];
                int weight = edge[1];

                int newCost = cost + weight;

                if (newCost < dist[v]) {
                    dist[v] = newCost;

                    if (weight == 0) {
                        dq.addFirst(new int[]{v, newCost});
                    } else {
                        dq.addLast(new int[]{v, newCost});
                    }
                }
            }
        }

        return -1;
    }
}