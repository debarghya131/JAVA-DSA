import java.util.*;

public class GraphProblems {
    // Cycle detection in directed graphs and topological sort.
    public static boolean hasCycleDirected(List<List<Integer>> graph) {
        int[] state = new int[graph.size()];
        for (int node = 0; node < graph.size(); node++) {
            if (state[node] == 0 && dfsCycle(graph, node, state)) return true;
        }
        return false;
    }

    private static boolean dfsCycle(List<List<Integer>> graph, int node, int[] state) {
        state[node] = 1;
        for (int next : graph.get(node)) {
            if (state[next] == 1) return true;
            if (state[next] == 0 && dfsCycle(graph, next, state)) return true;
        }
        state[node] = 2;
        return false;
    }

    public static List<Integer> topologicalSort(List<List<Integer>> graph) {
        int[] indegree = new int[graph.size()];
        for (int node = 0; node < graph.size(); node++) {
            for (int next : graph.get(node)) indegree[next]++;
        }
        Queue<Integer> queue = new ArrayDeque<>();
        for (int node = 0; node < graph.size(); node++) if (indegree[node] == 0) queue.offer(node);
        List<Integer> order = new ArrayList<>();
        while (!queue.isEmpty()) {
            int node = queue.poll();
            order.add(node);
            for (int next : graph.get(node)) {
                if (--indegree[next] == 0) queue.offer(next);
            }
        }
        return order;
    }

    public static boolean isBipartite(List<List<Integer>> graph) {
        int[] color = new int[graph.size()];
        Arrays.fill(color, -1);
        for (int start = 0; start < graph.size(); start++) {
            if (color[start] != -1) continue;
            Queue<Integer> queue = new ArrayDeque<>();
            queue.offer(start);
            color[start] = 0;
            while (!queue.isEmpty()) {
                int node = queue.poll();
                for (int next : graph.get(node)) {
                    if (color[next] == -1) {
                        color[next] = color[node] ^ 1;
                        queue.offer(next);
                    } else if (color[next] == color[node]) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    public static boolean canFinishCourses(int courses, int[][] prerequisites) {
        List<List<Integer>> graph = new ArrayList<>();
        for (int i = 0; i < courses; i++) graph.add(new ArrayList<>());
        int[] indegree = new int[courses];
        for (int[] edge : prerequisites) {
            graph.get(edge[1]).add(edge[0]);
            indegree[edge[0]]++;
        }
        Queue<Integer> queue = new ArrayDeque<>();
        for (int i = 0; i < courses; i++) if (indegree[i] == 0) queue.offer(i);
        int visited = 0;
        while (!queue.isEmpty()) {
            int node = queue.poll();
            visited++;
            for (int next : graph.get(node)) {
                if (--indegree[next] == 0) queue.offer(next);
            }
        }
        return visited == courses;
    }
}
