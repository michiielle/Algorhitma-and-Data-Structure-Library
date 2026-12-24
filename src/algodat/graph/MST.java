package algodat.graph;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.PriorityQueue;

/**
 * Minimum Spanning Tree algorithms for undirected graphs:
 * Kruskal's algorithm (with path-compressed, union-by-rank Disjoint Set)
 * and Prim's algorithm (with a min-heap {@link PriorityQueue}).
 */
public class MST {

    private MST() {
    }

    /**
     * Internal Disjoint Set Union (Union-Find) with path compression and union by rank.
     */
    private static final class DisjointSet {
        private final int[] parent;
        private final int[] rank;

        DisjointSet(int size) {
            this.parent = new int[size];
            this.rank = new int[size];
            for (int i = 0; i < size; i++) {
                parent[i] = i;
                rank[i] = 0;
            }
        }

        int find(int x) {
            if (parent[x] != x) {
                parent[x] = find(parent[x]);
            }
            return parent[x];
        }

        boolean union(int a, int b) {
            int rootA = find(a);
            int rootB = find(b);
            if (rootA == rootB) {
                return false;
            }
            if (rank[rootA] < rank[rootB]) {
                parent[rootA] = rootB;
            } else if (rank[rootA] > rank[rootB]) {
                parent[rootB] = rootA;
            } else {
                parent[rootB] = rootA;
                rank[rootA]++;
            }
            return true;
        }
    }

    /**
     * Computes an MST (or minimum spanning forest if disconnected) using Kruskal's algorithm.
     */
    public static List<Edge> kruskal(Graph graph) {
        validateUndirected(graph, "Kruskal");
        List<Edge> sortedEdges = new ArrayList<>(graph.getEdges());
        Collections.sort(sortedEdges);

        DisjointSet ds = new DisjointSet(graph.getVertices());
        List<Edge> mst = new ArrayList<>();
        int targetEdges = graph.getVertices() - 1;

        for (Edge edge : sortedEdges) {
            if (edge.getSrc() == edge.getDest()) {
                continue;
            }
            if (ds.union(edge.getSrc(), edge.getDest())) {
                mst.add(edge);
                if (mst.size() == targetEdges) {
                    break;
                }
            }
        }
        return mst;
    }

    /**
     * Computes an MST spanning the component reachable from {@code start} using Prim's algorithm.
     */
    public static List<Edge> prim(Graph graph, int start) {
        validateUndirected(graph, "Prim");
        int n = graph.getVertices();
        if (start < 0 || start >= n) {
            throw new IllegalArgumentException("Start vertex out of range: " + start);
        }

        boolean[] inMST = new boolean[n];
        PriorityQueue<Edge> pq = new PriorityQueue<>();
        List<Edge> mst = new ArrayList<>();

        inMST[start] = true;
        for (Edge edge : graph.getNeighbors(start)) {
            if (edge.getDest() != start) {
                pq.add(edge);
            }
        }

        while (!pq.isEmpty() && mst.size() < n - 1) {
            Edge candidate = pq.poll();
            int next = candidate.getDest();
            if (inMST[next]) {
                continue;
            }
            inMST[next] = true;
            mst.add(candidate);

            for (Edge edge : graph.getNeighbors(next)) {
                if (!inMST[edge.getDest()]) {
                    pq.add(edge);
                }
            }
        }
        return mst;
    }

    public static int totalWeight(List<Edge> mstEdges) {
        int sum = 0;
        for (Edge edge : mstEdges) {
            sum += edge.getWeight();
        }
        return sum;
    }

    public static void printMST(String title, List<Edge> mstEdges, Graph graph) {
        System.out.println("=== " + title + " ===");
        int total = 0;
        for (Edge edge : mstEdges) {
            System.out.println("  " + graph.getLabel(edge.getSrc())
                    + " - " + graph.getLabel(edge.getDest())
                    + " (weight " + edge.getWeight() + ")");
            total += edge.getWeight();
        }
        System.out.println("Total MST weight: " + total + " (" + mstEdges.size() + " edges)");
    }

    private static void validateUndirected(Graph graph, String algorithm) {
        if (graph == null) {
            throw new IllegalArgumentException("Graph cannot be null.");
        }
        if (graph.isDirected()) {
            throw new IllegalArgumentException(algorithm + " MST requires an undirected graph.");
        }
    }
}
