import java.util.*;

public class GraphBasicsProblems {
    // Graph representation using adjacency list and matrix.
    public static List<List<Integer>> buildAdjList(int vertices, int[][] edges, boolean undirected) {
        List<List<Integer>> graph = new ArrayList<>();
        for (int i = 0; i < vertices; i++) graph.add(new ArrayList<>());
        for (int[] edge : edges) {
            graph.get(edge[0]).add(edge[1]);
            if (undirected) graph.get(edge[1]).add(edge[0]);
        }
        return graph;
    }

    public static int[][] buildAdjMatrix(int vertices, int[][] edges, boolean undirected) {
        int[][] matrix = new int[vertices][vertices];
        for (int[] edge : edges) {
            matrix[edge[0]][edge[1]] = 1;
            if (undirected) matrix[edge[1]][edge[0]] = 1;
        }
        return matrix;
    }

    public static int degree(List<List<Integer>> graph, int node) {
        return graph.get(node).size();
    }

    public static int edgeCount(List<List<Integer>> graph, boolean directed) {
        int total = 0;
        for (List<Integer> neighbors : graph) total += neighbors.size();
        return directed ? total : total / 2;
    }
}
