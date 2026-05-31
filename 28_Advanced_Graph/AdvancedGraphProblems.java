import java.util.*;

public class AdvancedGraphProblems {
    // DSU, Kosaraju SCC, and other advanced graph helpers.
    public static class DSU {
        private final int[] parent;
        private final int[] rank;

        public DSU(int n) {
            parent = new int[n];
            rank = new int[n];
            for (int i = 0; i < n; i++) parent[i] = i;
        }

        public int find(int x) {
            if (parent[x] != x) parent[x] = find(parent[x]);
            return parent[x];
        }

        public boolean union(int a, int b) {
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

    public static int kosarajuSccCount(List<List<Integer>> graph) {
        int n = graph.size();
        boolean[] visited = new boolean[n];
        Deque<Integer> order = new ArrayDeque<>();
        for (int node = 0; node < n; node++) if (!visited[node]) dfs1(graph, node, visited, order);
        List<List<Integer>> reversed = new ArrayList<>();
        for (int i = 0; i < n; i++) reversed.add(new ArrayList<>());
        for (int node = 0; node < n; node++) for (int next : graph.get(node)) reversed.get(next).add(node);
        Arrays.fill(visited, false);
        int count = 0;
        while (!order.isEmpty()) {
            int node = order.pop();
            if (!visited[node]) {
                count++;
                dfs2(reversed, node, visited);
            }
        }
        return count;
    }

    private static void dfs1(List<List<Integer>> graph, int node, boolean[] visited, Deque<Integer> order) {
        visited[node] = true;
        for (int next : graph.get(node)) if (!visited[next]) dfs1(graph, next, visited, order);
        order.push(node);
    }

    private static void dfs2(List<List<Integer>> graph, int node, boolean[] visited) {
        visited[node] = true;
        for (int next : graph.get(node)) if (!visited[next]) dfs2(graph, next, visited);
    }

    public static int connectedComponents(int vertices, int[][] edges) {
        DSU dsu = new DSU(vertices);
        for (int[] edge : edges) dsu.union(edge[0], edge[1]);
        Set<Integer> components = new HashSet<>();
        for (int i = 0; i < vertices; i++) components.add(dsu.find(i));
        return components.size();
    }
}
