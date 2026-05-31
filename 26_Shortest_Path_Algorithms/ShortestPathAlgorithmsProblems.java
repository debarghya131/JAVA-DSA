import java.util.*;

public class ShortestPathAlgorithmsProblems {
    // Dijkstra, Bellman-Ford, and weighted graph shortest paths.
    public static int[] dijkstra(List<List<int[]>> graph, int start) {
        int n = graph.size();
        int[] dist = new int[n];
        Arrays.fill(dist, Integer.MAX_VALUE / 4);
        dist[start] = 0;
        PriorityQueue<int[]> pq = new PriorityQueue<>(Comparator.comparingInt(a -> a[0]));
        pq.offer(new int[] {0, start});
        while (!pq.isEmpty()) {
            int[] current = pq.poll();
            int distance = current[0], node = current[1];
            if (distance != dist[node]) continue;
            for (int[] edge : graph.get(node)) {
                int next = edge[0], weight = edge[1];
                if (dist[node] + weight < dist[next]) {
                    dist[next] = dist[node] + weight;
                    pq.offer(new int[] {dist[next], next});
                }
            }
        }
        return dist;
    }

    public static long[] bellmanFord(int vertices, int[][] edges, int source) {
        long[] dist = new long[vertices];
        Arrays.fill(dist, Long.MAX_VALUE / 4);
        dist[source] = 0;
        for (int i = 0; i < vertices - 1; i++) {
            boolean changed = false;
            for (int[] edge : edges) {
                int u = edge[0], v = edge[1], w = edge[2];
                if (dist[u] + w < dist[v]) {
                    dist[v] = dist[u] + w;
                    changed = true;
                }
            }
            if (!changed) break;
        }
        return dist;
    }

    public static int[][] floydWarshall(int[][] matrix) {
        int n = matrix.length;
        int[][] dist = new int[n][n];
        for (int i = 0; i < n; i++) dist[i] = Arrays.copyOf(matrix[i], n);
        for (int k = 0; k < n; k++) {
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    if (dist[i][k] >= Integer.MAX_VALUE / 4 || dist[k][j] >= Integer.MAX_VALUE / 4) continue;
                    dist[i][j] = Math.min(dist[i][j], dist[i][k] + dist[k][j]);
                }
            }
        }
        return dist;
    }
}
