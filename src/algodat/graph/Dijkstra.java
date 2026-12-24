package algodat.graph;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.PriorityQueue;

/**
 * Single-source shortest paths using Dijkstra's algorithm with a min-heap
 * {@link PriorityQueue}, negative-weight guard, stale-entry skipping,
 * and path reconstruction.
 */
public class Dijkstra {

    private Dijkstra() {
    }

    private static final class PQEntry implements Comparable<PQEntry> {
        final int vertex;
        final int distance;

        PQEntry(int vertex, int distance) {
            this.vertex = vertex;
            this.distance = distance;
        }

        @Override
        public int compareTo(PQEntry other) {
            return Integer.compare(this.distance, other.distance);
        }
    }

    /**
     * Result container holding shortest distances, predecessor pointers, and path reconstruction.
     */
    public static final class Result {
        private final int source;
        private final int[] distances;
        private final int[] parents;

        public Result(int source, int[] distances, int[] parents) {
            this.source = source;
            this.distances = distances;
            this.parents = parents;
        }

        public int getSource() {
            return source;
        }

        public int getDistance(int dest) {
            return distances[dest];
        }

        public int[] getDistances() {
            return Arrays.copyOf(distances, distances.length);
        }

        public int[] getParents() {
            return Arrays.copyOf(parents, parents.length);
        }

        public boolean isReachable(int dest) {
            return distances[dest] < Graph.INF;
        }

        /**
         * Reconstructs the shortest path from {@code source} to {@code dest} as vertex indices.
         * Returns an empty list if {@code dest} is unreachable.
         */
        public List<Integer> getPath(int dest) {
            if (!isReachable(dest)) {
                return Collections.emptyList();
            }
            List<Integer> path = new ArrayList<>();
            int curr = dest;
            while (curr != -1) {
                path.add(curr);
                curr = parents[curr];
            }
            Collections.reverse(path);
            return path;
        }

        public void printResult(Graph graph) {
            System.out.println("=== Dijkstra Shortest Paths (source: " + graph.getLabel(source) + ") ===");
            for (int v = 0; v < distances.length; v++) {
                if (!isReachable(v)) {
                    System.out.println("  " + graph.getLabel(source) + " -> " + graph.getLabel(v)
                            + " : INF (unreachable)");
                } else {
                    List<Integer> path = getPath(v);
                    StringBuilder sb = new StringBuilder();
                    for (int i = 0; i < path.size(); i++) {
                        sb.append(graph.getLabel(path.get(i)));
                        if (i < path.size() - 1) {
                            sb.append(" -> ");
                        }
                    }
                    System.out.println("  " + graph.getLabel(source) + " -> " + graph.getLabel(v)
                            + " : dist = " + distances[v] + ", path = " + sb);
                }
            }
        }
    }

    /**
     * Computes single-source shortest paths from {@code source} in O((V + E) log V) time.
     * Throws {@link IllegalArgumentException} if any edge in the graph has a negative weight.
     */
    public static Result shortestPath(Graph graph, int source) {
        if (graph == null) {
            throw new IllegalArgumentException("Graph cannot be null.");
        }
        int n = graph.getVertices();
        if (source < 0 || source >= n) {
            throw new IllegalArgumentException("Source vertex out of range: " + source);
        }
        for (Edge edge : graph.getEdges()) {
            if (edge.getWeight() < 0) {
                throw new IllegalArgumentException(
                        "Dijkstra does not support negative edge weights: " + edge);
            }
        }

        int[] dist = new int[n];
        int[] parent = new int[n];
        Arrays.fill(dist, Graph.INF);
        Arrays.fill(parent, -1);
        dist[source] = 0;

        PriorityQueue<PQEntry> pq = new PriorityQueue<>();
        pq.add(new PQEntry(source, 0));

        while (!pq.isEmpty()) {
            PQEntry current = pq.poll();
            int u = current.vertex;
            // Skip stale entries whose recorded distance is worse than the best known distance
            if (current.distance > dist[u]) {
                continue;
            }
            for (Edge edge : graph.getNeighbors(u)) {
                int v = edge.getDest();
                int newDist = dist[u] + edge.getWeight();
                if (newDist < dist[v]) {
                    dist[v] = newDist;
                    parent[v] = u;
                    pq.add(new PQEntry(v, newDist));
                }
            }
        }

        return new Result(source, dist, parent);
    }
}
