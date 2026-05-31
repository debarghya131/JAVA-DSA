import java.util.*;

public class DFSProblems {
    // DFS traversal and connected components.
    public static List<Integer> dfsTraversal(List<List<Integer>> graph, int start) {
        List<Integer> order = new ArrayList<>();
        boolean[] visited = new boolean[graph.size()];
        dfs(graph, start, visited, order);
        return order;
    }

    private static void dfs(List<List<Integer>> graph, int node, boolean[] visited, List<Integer> order) {
        visited[node] = true;
        order.add(node);
        for (int next : graph.get(node)) if (!visited[next]) dfs(graph, next, visited, order);
    }

    public static int connectedComponents(List<List<Integer>> graph) {
        boolean[] visited = new boolean[graph.size()];
        int count = 0;
        for (int node = 0; node < graph.size(); node++) {
            if (!visited[node]) {
                count++;
                dfs(graph, node, visited, new ArrayList<>());
            }
        }
        return count;
    }

    public static int[][] floodFill(int[][] image, int row, int col, int newColor) {
        int original = image[row][col];
        if (original == newColor) return image;
        fill(image, row, col, original, newColor);
        return image;
    }

    private static void fill(int[][] image, int row, int col, int original, int newColor) {
        if (row < 0 || col < 0 || row >= image.length || col >= image[0].length) return;
        if (image[row][col] != original) return;
        image[row][col] = newColor;
        fill(image, row + 1, col, original, newColor);
        fill(image, row - 1, col, original, newColor);
        fill(image, row, col + 1, original, newColor);
        fill(image, row, col - 1, original, newColor);
    }
}
