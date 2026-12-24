package algodat.graph;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Queue;

/**
 * Graph data structure supporting all 4 combinations:
 * {@code directed/undirected} &times; {@code weighted/unweighted}.
 * Maintains both an adjacency list and a unique edge list, with strict
 * {@code addEdge} overload validation matching the graph's weighted mode.
 */
public class Graph {
    public static final int INF = 1_000_000_000;

    private final int vertices;
    private final boolean directed;
    private final boolean weighted;
    private final String[] labels;
    private final List<List<Edge>> adjList;
    private final List<Edge> uniqueEdges;

    public Graph(int vertices, boolean directed, boolean weighted) {
        if (vertices <= 0) {
            throw new IllegalArgumentException("Vertex count must be greater than 0: " + vertices);
        }
        this.vertices = vertices;
        this.directed = directed;
        this.weighted = weighted;
        this.labels = new String[vertices];
        this.adjList = new ArrayList<>(vertices);
        this.uniqueEdges = new ArrayList<>();

        for (int i = 0; i < vertices; i++) {
            labels[i] = "V" + i;
            adjList.add(new ArrayList<>());
        }
    }

    /**
     * Convenience constructor creating a weighted graph (backward-compatible with original repo).
     */
    public Graph(int vertices, boolean directed) {
        this(vertices, directed, true);
    }

    public int getVertices() {
        return vertices;
    }

    public boolean isDirected() {
        return directed;
    }

    public boolean isWeighted() {
        return weighted;
    }

    public void setLabel(int vertex, String label) {
        validateVertex(vertex);
        if (label != null && !label.isBlank()) {
            labels[vertex] = label;
        }
    }

    public String getLabel(int vertex) {
        validateVertex(vertex);
        return labels[vertex];
    }

    private void validateVertex(int v) {
        if (v < 0 || v >= vertices) {
            throw new IllegalArgumentException("Vertex out of range: " + v + " (valid: 0.." + (vertices - 1) + ")");
        }
    }

    /**
     * Adds an unweighted edge (weight defaults to 1).
     * Throws {@link IllegalStateException} if called on a weighted graph.
     */
    public void addEdge(int src, int dest) {
        if (weighted) {
            throw new IllegalStateException(
                    "Weighted graph requires addEdge(src, dest, weight).");
        }
        addEdgeInternal(src, dest, 1);
    }

    /**
     * Adds a weighted edge.
     * Throws {@link IllegalStateException} if called on an unweighted graph.
     */
    public void addEdge(int src, int dest, int weight) {
        if (!weighted) {
            throw new IllegalStateException(
                    "Unweighted graph requires addEdge(src, dest) without weight.");
        }
        addEdgeInternal(src, dest, weight);
    }

    private void addEdgeInternal(int src, int dest, int weight) {
        validateVertex(src);
        validateVertex(dest);

        Edge edge = new Edge(src, dest, weight);
        adjList.get(src).add(edge);
        uniqueEdges.add(edge);

        if (!directed && src != dest) {
            adjList.get(dest).add(new Edge(dest, src, weight));
        }
    }

    public List<Edge> getNeighbors(int vertex) {
        validateVertex(vertex);
        return Collections.unmodifiableList(adjList.get(vertex));
    }

    public List<Edge> getEdges() {
        return Collections.unmodifiableList(uniqueEdges);
    }

    public int getEdgeCount() {
        return uniqueEdges.size();
    }

    public void printAdjacencyList() {
        String mode = (directed ? "Directed" : "Undirected") + ", "
                + (weighted ? "Weighted" : "Unweighted");
        System.out.println("=== Adjacency List (" + mode + ") ===");
        for (int i = 0; i < vertices; i++) {
            System.out.printf("%-3s -> ", labels[i]);
            List<Edge> neighbors = adjList.get(i);
            if (neighbors.isEmpty()) {
                System.out.print("(empty)");
            } else {
                for (int j = 0; j < neighbors.size(); j++) {
                    Edge e = neighbors.get(j);
                    if (weighted) {
                        System.out.print(labels[e.getDest()] + "(" + e.getWeight() + ")");
                    } else {
                        System.out.print(labels[e.getDest()]);
                    }
                    if (j < neighbors.size() - 1) {
                        System.out.print(" -> ");
                    }
                }
            }
            System.out.println();
        }
    }

    public void printAdjacencyMatrix() {
        int[][] matrix = new int[vertices][vertices];
        for (int r = 0; r < vertices; r++) {
            for (int c = 0; c < vertices; c++) {
                matrix[r][c] = weighted ? ((r == c) ? 0 : INF) : 0;
            }
        }
        for (Edge e : uniqueEdges) {
            int u = e.getSrc();
            int v = e.getDest();
            int w = e.getWeight();
            if (weighted) {
                if (w < matrix[u][v]) {
                    matrix[u][v] = w;
                }
                if (!directed && w < matrix[v][u]) {
                    matrix[v][u] = w;
                }
            } else {
                matrix[u][v] = 1;
                if (!directed) {
                    matrix[v][u] = 1;
                }
            }
        }

        System.out.println("=== Adjacency Matrix ===");
        System.out.printf("%-4s", "");
        for (int c = 0; c < vertices; c++) {
            System.out.printf("%-5s", labels[c]);
        }
        System.out.println();
        System.out.printf("%-4s", "");
        for (int c = 0; c < vertices; c++) {
            System.out.print("-----");
        }
        System.out.println();

        for (int r = 0; r < vertices; r++) {
            System.out.printf("%-4s", labels[r] + "|");
            for (int c = 0; c < vertices; c++) {
                if (weighted && matrix[r][c] >= INF) {
                    System.out.printf("%-5s", "INF");
                } else {
                    System.out.printf("%-5d", matrix[r][c]);
                }
            }
            System.out.println();
        }
    }

    /**
     * Breadth-First Search traversal starting at {@code start}.
     */
    public List<Integer> bfs(int start) {
        validateVertex(start);
        boolean[] visited = new boolean[vertices];
        Queue<Integer> queue = new ArrayDeque<>();
        List<Integer> order = new ArrayList<>();

        visited[start] = true;
        queue.add(start);

        while (!queue.isEmpty()) {
            int u = queue.poll();
            order.add(u);
            for (Edge e : adjList.get(u)) {
                int v = e.getDest();
                if (!visited[v]) {
                    visited[v] = true;
                    queue.add(v);
                }
            }
        }
        return order;
    }

    public void printBFS(int start) {
        List<Integer> order = bfs(start);
        System.out.print("BFS (" + labels[start] + "): ");
        for (int v : order) {
            System.out.print(labels[v] + " ");
        }
        System.out.println();
    }

    /**
     * Depth-First Search traversal starting at {@code start}.
     */
    public List<Integer> dfs(int start) {
        validateVertex(start);
        boolean[] visited = new boolean[vertices];
        List<Integer> order = new ArrayList<>();
        dfsHelper(start, visited, order);
        return order;
    }

    private void dfsHelper(int u, boolean[] visited, List<Integer> order) {
        visited[u] = true;
        order.add(u);
        for (Edge e : adjList.get(u)) {
            int v = e.getDest();
            if (!visited[v]) {
                dfsHelper(v, visited, order);
            }
        }
    }

    public void printDFS(int start) {
        List<Integer> order = dfs(start);
        System.out.print("DFS (" + labels[start] + "): ");
        for (int v : order) {
            System.out.print(labels[v] + " ");
        }
        System.out.println();
    }
}
