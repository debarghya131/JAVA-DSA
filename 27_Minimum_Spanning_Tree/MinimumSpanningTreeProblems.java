import java.util.*;

public class MinimumSpanningTreeProblems {
    // Prim's and Kruskal's algorithms.
    public static int primMST(List<List<int[]>> graph) {
        boolean[] visited = new boolean[graph.size()];
        PriorityQueue<int[]> pq = new PriorityQueue<>(Comparator.comparingInt(a -> a[0]));
        pq.offer(new int[] {0, 0});
        int total = 0;
        while (!pq.isEmpty()) {
            int[] current = pq.poll();
            int weight = current[0], node = current[1];
            if (visited[node]) continue;
            visited[node] = true;
            total += weight;
            for (int[] edge : graph.get(node)) {
                if (!visited[edge[0]]) pq.offer(new int[] {edge[1], edge[0]});
            }
        }
        return total;
    }

    private static class DSU {
        int[] parent, rank;

        DSU(int n) {
            parent = new int[n];
            rank = new int[n];
            for (int i = 0; i < n; i++) parent[i] = i;
        }

        int find(int x) {
            if (parent[x] != x) parent[x] = find(parent[x]);
            return parent[x];
        }

        boolean union(int a, int b) {
            a = find(a);
            b = find(b);
            if (a == b) return false;
            if (rank[a] < rank[b]) {
                parent[a] = b;
            } else if (rank[a] > rank[b]) {
                parent[b] = a;
            } else {
                parent[b] = a;
                rank[a]++;
            }
            return true;
        }
    }

    public static int kruskalMST(int vertices, int[][] edges) {
        Arrays.sort(edges, Comparator.comparingInt(a -> a[2]));
        DSU dsu = new DSU(vertices);
        int total = 0;
        for (int[] edge : edges) {
            if (dsu.union(edge[0], edge[1])) total += edge[2];
        }
        return total;
    }

    public static int minCostConnectPoints(int[][] points) {
        int n = points.length;
        boolean[] visited = new boolean[n];
        int[] best = new int[n];
        Arrays.fill(best, Integer.MAX_VALUE);
        best[0] = 0;
        int total = 0;
        for (int i = 0; i < n; i++) {
            int node = -1;
            for (int j = 0; j < n; j++) {
                if (!visited[j] && (node == -1 || best[j] < best[node])) node = j;
            }
            visited[node] = true;
            total += best[node];
            for (int next = 0; next < n; next++) {
                if (!visited[next]) {
                    int dist = Math.abs(points[node][0] - points[next][0]) + Math.abs(points[node][1] - points[next][1]);
                    best[next] = Math.min(best[next], dist);
                }
            }
        }
        return total;
    }
}
