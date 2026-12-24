package algodat.demo;

import algodat.graph.CycleDetection;
import algodat.graph.Dijkstra;
import algodat.graph.Edge;
import algodat.graph.Graph;
import algodat.graph.MST;
import java.util.List;

public class GraphDemo {
    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("DEMO: GRAPH MODULE");
        System.out.println("========================================");

        // 1. Undirected Weighted Graph (original dataset A..F)
        System.out.println("\n--- 1. Undirected Weighted Graph (A-F) ---");
        Graph g = new Graph(6, false, true);
        String[] names = {"A", "B", "C", "D", "E", "F"};
        for (int i = 0; i < names.length; i++) {
            g.setLabel(i, names[i]);
        }
        g.addEdge(0, 1, 5); // A-B
        g.addEdge(0, 2, 4); // A-C
        g.addEdge(1, 2, 3); // B-C
        g.addEdge(1, 3, 6); // B-D
        g.addEdge(1, 4, 7); // B-E
        g.addEdge(2, 3, 8); // C-D
        g.addEdge(2, 4, 9); // C-E
        g.addEdge(3, 4, 4); // D-E
        g.addEdge(3, 5, 3); // D-F
        g.addEdge(4, 5, 5); // E-F

        g.printAdjacencyList();
        System.out.println();
        g.printAdjacencyMatrix();
        System.out.println();
        g.printBFS(0);
        g.printDFS(0);
        System.out.println("hasCycle=" + CycleDetection.hasCycle(g));
        System.out.println();

        // 2. Kruskal & Prim MST comparison
        List<Edge> kruskalEdges = MST.kruskal(g);
        List<Edge> primEdges = MST.prim(g, 0);
        int kWeight = MST.totalWeight(kruskalEdges);
        int pWeight = MST.totalWeight(primEdges);
        MST.printMST("Kruskal MST", kruskalEdges, g);
        MST.printMST("Prim MST (start: A)", primEdges, g);
        if (kWeight != pWeight) {
            throw new AssertionError("MST mismatch: Kruskal=" + kWeight + " vs Prim=" + pWeight);
        }
        System.out.println("Verification OK: Kruskal weight == Prim weight == " + kWeight);
        System.out.println();

        // 3. Dijkstra Shortest Paths
        Dijkstra.Result dijkstraRes = Dijkstra.shortestPath(g, 0);
        dijkstraRes.printResult(g);
        System.out.println();

        // 4. All 4 Graph combinations & strict addEdge validation
        System.out.println("--- 2. Strict addEdge Overload Validation ---");
        Graph unweightedDir = new Graph(3, true, false);
        unweightedDir.addEdge(0, 1);
        unweightedDir.addEdge(1, 2);
        try {
            unweightedDir.addEdge(0, 2, 10);
            throw new AssertionError("Expected error adding weighted edge to unweighted graph!");
        } catch (IllegalStateException ex) {
            System.out.println("Unweighted guard OK: " + ex.getMessage());
        }
        try {
            g.addEdge(0, 5);
            throw new AssertionError("Expected error adding unweighted edge to weighted graph!");
        } catch (IllegalStateException ex) {
            System.out.println("Weighted guard OK  : " + ex.getMessage());
        }

        // 5. CycleDetection matrix (directed & undirected edge cases)
        System.out.println("\n--- 3. CycleDetection Cases ---");
        System.out.println("Directed DAG hasCycle              : " + CycleDetection.hasCycle(unweightedDir));
        unweightedDir.addEdge(2, 0);
        System.out.println("Directed cycle (0->1->2->0)        : " + CycleDetection.hasCycle(unweightedDir));

        Graph tree = new Graph(3, false, false);
        tree.addEdge(0, 1);
        tree.addEdge(1, 2);
        System.out.println("Undirected path (no cycle)         : " + CycleDetection.hasCycle(tree));

        Graph selfLoop = new Graph(2, false, false);
        selfLoop.addEdge(0, 0);
        System.out.println("Undirected self-loop               : " + CycleDetection.hasCycle(selfLoop));

        Graph parallel = new Graph(2, false, false);
        parallel.addEdge(0, 1);
        parallel.addEdge(0, 1);
        System.out.println("Undirected parallel edges          : " + CycleDetection.hasCycle(parallel));

        if (CycleDetection.hasCycle(tree)
                || !CycleDetection.hasCycle(unweightedDir)
                || !CycleDetection.hasCycle(selfLoop)
                || !CycleDetection.hasCycle(parallel)) {
            throw new AssertionError("CycleDetection invariant failed!");
        }

        // 6. Negative-weight guard for Dijkstra + unreachable vertex check
        System.out.println("\n--- 4. Dijkstra Negative-Weight & Unreachable Guards ---");
        Graph negGraph = new Graph(3, true, true);
        negGraph.addEdge(0, 1, 2);
        negGraph.addEdge(1, 2, -5);
        try {
            Dijkstra.shortestPath(negGraph, 0);
            throw new AssertionError("Expected negative-weight exception in Dijkstra!");
        } catch (IllegalArgumentException ex) {
            System.out.println("Negative-weight guard OK: " + ex.getMessage());
        }

        Graph disconnected = new Graph(4, true, true);
        disconnected.addEdge(0, 1, 3);
        Dijkstra.Result discRes = Dijkstra.shortestPath(disconnected, 0);
        System.out.println("Unreachable vertex 3 path empty? " + discRes.getPath(3).isEmpty());
        if (!discRes.getPath(3).isEmpty()) {
            throw new AssertionError("Expected empty path for unreachable vertex!");
        }
    }
}
