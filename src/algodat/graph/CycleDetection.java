package algodat.graph;

/**
 * Cycle detection for both directed and undirected graphs.
 * <ul>
 *   <li><b>Directed</b>: 3-state DFS ({@code UNVISITED=0}, {@code VISITING=1}, {@code VISITED=2}).</li>
 *   <li><b>Undirected</b>: parent-tracking DFS that correctly detects self-loops and parallel edges.</li>
 * </ul>
 */
public class CycleDetection {
    private static final int UNVISITED = 0;
    private static final int VISITING = 1;
    private static final int VISITED = 2;

    private CycleDetection() {
    }

    public static boolean hasCycle(Graph graph) {
        if (graph == null) {
            throw new IllegalArgumentException("Graph cannot be null.");
        }
        return graph.isDirected() ? hasCycleDirected(graph) : hasCycleUndirected(graph);
    }

    private static boolean hasCycleDirected(Graph graph) {
        int n = graph.getVertices();
        int[] state = new int[n];
        for (int u = 0; u < n; u++) {
            if (state[u] == UNVISITED && dfsDirected(graph, u, state)) {
                return true;
            }
        }
        return false;
    }

    private static boolean dfsDirected(Graph graph, int u, int[] state) {
        state[u] = VISITING;
        for (Edge edge : graph.getNeighbors(u)) {
            int v = edge.getDest();
            if (state[v] == VISITING) {
                return true;
            }
            if (state[v] == UNVISITED && dfsDirected(graph, v, state)) {
                return true;
            }
        }
        state[u] = VISITED;
        return false;
    }

    private static boolean hasCycleUndirected(Graph graph) {
        int n = graph.getVertices();
        boolean[] visited = new boolean[n];
        for (int u = 0; u < n; u++) {
            if (!visited[u] && dfsUndirected(graph, u, -1, visited)) {
                return true;
            }
        }
        return false;
    }

    private static boolean dfsUndirected(Graph graph, int u, int parent, boolean[] visited) {
        visited[u] = true;
        boolean skippedParentEdge = false;
        for (Edge edge : graph.getNeighbors(u)) {
            int v = edge.getDest();
            // Self-loop immediately forms a cycle of length 1
            if (v == u) {
                return true;
            }
            if (!visited[v]) {
                if (dfsUndirected(graph, v, u, visited)) {
                    return true;
                }
            } else if (v == parent) {
                // Skip only the single edge used to enter u; a second edge to parent is a parallel-edge cycle
                if (!skippedParentEdge) {
                    skippedParentEdge = true;
                } else {
                    return true;
                }
            } else {
                // Back-edge to an already visited non-parent vertex
                return true;
            }
        }
        return false;
    }
}
