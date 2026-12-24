[ Home ](../README.md) | [ LinkedList ](LINKED_LIST.md) | [ Sorting ](SORTING.md) | [ Stack ](STACK.md) | [ Queue ](QUEUE.md) | [ Tree ](TREE.md) | **[ Graph ]** | [ Report ](TECHNICAL_REPORT.md)

---

# Module: `algodat.graph`

Graph representation supporting all 4 combinations (`directed/undirected × weighted/unweighted`), cycle detection, minimum spanning trees, and priority-queue shortest paths.

## Overview

| Class | Responsibility | Key Techniques |
| --- | --- | --- |
| `Edge` | Immutable edge value object | Implements `Comparable<Edge>` by weight |
| `Graph` | Adjacency list + unique edge list | Strict `addEdge` overload validation, vertex labels, matrix printer, BFS, DFS |
| `CycleDetection` | Directed & undirected cycle checks | 3-state DFS (directed); parent-tracking DFS with self-loop & parallel-edge handling (undirected) |
| `MST` | Minimum Spanning Tree algorithms | Kruskal (path-compressed union-by-rank DSU) + Prim (min-heap `PriorityQueue`) |
| `Dijkstra` | Single-source shortest paths | Min-heap `PriorityQueue`, negative-weight guard, stale-entry skipping, path reconstruction |

## API Reference

| Class | Method Signature | Description |
| --- | --- | --- |
| `Edge` | `Edge(int src, int dest, int weight)`, `Edge(int src, int dest)` | Construct weighted or unweighted edge (default weight `1`) |
| `Edge` | `getSrc()`, `getDest()`, `getWeight()`, `compareTo(Edge)` | Field accessors and weight ordering |
| `Graph` | `Graph(int vertices, boolean directed, boolean weighted)` | Create graph in any of the 4 modes |
| `Graph` | `Graph(int vertices, boolean directed)` | Convenience constructor (`weighted = true`) |
| `Graph` | `addEdge(int src, int dest)` | Unweighted mode only; throws `IllegalStateException` if weighted |
| `Graph` | `addEdge(int src, int dest, int weight)` | Weighted mode only; throws `IllegalStateException` if unweighted |
| `Graph` | `setLabel(int, String)`, `getLabel(int)`, `getNeighbors(int)`, `getEdges()`, `getEdgeCount()` | Metadata and topology access |
| `Graph` | `bfs(int start)`, `printBFS(int)`, `dfs(int start)`, `printDFS(int)` | Graph traversals returning `List<Integer>` or printing |
| `Graph` | `printAdjacencyList()`, `printAdjacencyMatrix()` | Formatted graph views |
| `CycleDetection` | `hasCycle(Graph graph)` | Detects cycles in directed or undirected graphs |
| `MST` | `kruskal(Graph graph)` | Returns `List<Edge>` for MST (or spanning forest if disconnected) |
| `MST` | `prim(Graph graph, int start)` | Returns `List<Edge>` for MST spanning `start`'s component |
| `MST` | `totalWeight(List<Edge>)`, `printMST(String title, List<Edge>, Graph)` | Sum weights and display MST |
| `Dijkstra` | `shortestPath(Graph graph, int source)` | Returns `Dijkstra.Result`; throws on negative edge weights |
| `Dijkstra.Result` | `getDistance(int)`, `getDistances()`, `getParents()`, `isReachable(int)`, `getPath(int)`, `printResult(Graph)` | Distance queries and shortest-path reconstruction |

## Time & Space Complexity

| Algorithm | Time Complexity | Space Complexity |
| --- | --- | --- |
| `Graph.addEdge` | O(1) | O(V + E) total |
| `Graph.bfs` / `Graph.dfs` | O(V + E) | O(V) |
| `CycleDetection.hasCycle` | O(V + E) | O(V) |
| `MST.kruskal` | O(E log E) | O(V + E) |
| `MST.prim` | O((V + E) log V) | O(V + E) |
| `Dijkstra.shortestPath` | O((V + E) log V) | O(V + E) |

## Usage Example

```java
import algodat.graph.CycleDetection;
import algodat.graph.Dijkstra;
import algodat.graph.Graph;
import algodat.graph.MST;

Graph g = new Graph(4, false, true);
g.addEdge(0, 1, 4);
g.addEdge(0, 2, 2);
g.addEdge(1, 2, 1);
g.addEdge(1, 3, 5);
g.addEdge(2, 3, 8);

System.out.println("Has cycle: " + CycleDetection.hasCycle(g)); // true
System.out.println("Kruskal weight: " + MST.totalWeight(MST.kruskal(g))); // 8
System.out.println("Prim weight   : " + MST.totalWeight(MST.prim(g, 0))); // 8

Dijkstra.Result res = Dijkstra.shortestPath(g, 0);
System.out.println("0 -> 3 dist: " + res.getDistance(3) + ", path: " + res.getPath(3)); // 8, [0, 2, 1, 3]
```

## Run Demo

```bash
java -cp out algodat.demo.GraphDemo
```

---

Prev: [ Tree ](TREE.md) | [ Home ](../README.md) | Next: [ Report ](TECHNICAL_REPORT.md)
