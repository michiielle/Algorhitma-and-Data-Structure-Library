[ Home ](../README.md) | [ LinkedList ](LINKED_LIST.md) | [ Sorting ](SORTING.md) | [ Stack ](STACK.md) | [ Queue ](QUEUE.md) | [ Tree ](TREE.md) | [ Graph ](GRAPH.md) | **[ Report ]**

---

# Algodat Technical Report

Architectural overview, audit summary, complexity matrix, verification results, and packaging guide for the upgraded **Algodat** Java 17+ library.

## 1. Repository Audit & Refactoring Summary

| Area | Original State (`MichelLibrary`) | Upgraded State (`src/algodat/`) |
| --- | --- | --- |
| Packaging & Layout | Unorganized `MichelLibrary/` with stray `.class` files in `MichelLibrary/bin/` | Clean `src/algodat/` package hierarchy with `.gitignore` ignoring `*.class`, `out/`, `build/`, `*.jar`, IDE/OS files |
| Entry Points | 6 duplicate `*Main.java` files alongside 6 `*Demo.java` files | Single deduplicated `algodat.demo` package (`6` module demos + `AllDemos`) |
| Linked Lists | Single monolithic `LinkedList.java` with nested static inner classes | Separate `Node`, `DoubleNode`, abstract `LinkedList`, `SinglyLinkedList`, `CircularSinglyLinkedList`, `DoublyLinkedList`, `CircularDoublyLinkedList`, plus preserved `DummyLinkedList` |
| Sorting | Primitive array overloads only (`Bubble`, `Selection`, `Insertion`, `Merge`, `Quick`, `Shell`, `Heap`) | All 5 core sorts support `sort(LinkedList)` via `getHead`/`setHead`/`getTail`/`setTail` (circular-safe), plus all array overloads & bonus `ShellSort`/`HeapSort` preserved |
| Stack | Concrete array `Stack` + standalone `LinkedStack` with private node | `Stack` interface, `ArrayStack`, `LinkedStack` composing `SinglyLinkedList`, upgraded `InfixToPostfix` |
| Queue | Concrete array `Queue` + standalone `LinkedQueue` + unsorted `PriorityQueue` | `Queue` interface, `CircularArrayQueue`, `LinkedQueue` (via `SinglyLinkedList`), `DoublyLinkedQueue` (via `DoublyLinkedList`), `PriorityNode`, dynamic min-heap `PriorityQueue`, preserved `PalindromeChecker` |
| Tree | Single BST-only `Tree.java` with inner `Node` and `NodeQueue` | `TreeNode`, `BinaryTree` (level-order insert + 4 traversals), `BinarySearchTree` (extends `BinaryTree`), configurable dynamic `HeapTree` (Min/Max + O(n) `buildHeap` + 4 traversals) |
| Graph | Weighted-only `Graph.java` bundling O(V²) Dijkstra & Prim | `Edge`, 4-mode `Graph` (with strict `addEdge` overload guards), `CycleDetection` (3-state directed; self-loop & parallel-edge undirected), `MST` (Kruskal DSU + Prim PQ), `Dijkstra` (PQ, negative-weight guard, stale-entry skip, path reconstruction) |
| OOP / Models | None existed in source repo | Not fabricated; documented accurately in audit notes |
| Documentation | None (`0` `.md` files) | Tabbed `README.md` + `docs/*.md` module docs + this technical report |

## 2. ADT & Package Dependency Architecture

```mermaid
flowchart TD
    Demo["algodat.demo<br/>(AllDemos + 6 module demos)"]
    LL["algodat.linkedlist<br/>(Node, DoubleNode, LinkedList, SLL, CSLL, DLL, CDLL, Dummy)"]
    Sort["algodat.sorting<br/>(Bubble, Selection, Insertion, Merge, Quick, Shell, Heap)"]
    Stack["algodat.stack<br/>(Stack ADT, ArrayStack, LinkedStack, InfixToPostfix)"]
    Queue["algodat.queue<br/>(Queue ADT, CircularArray, Linked, DoublyLinked, PriorityNode, PQ, Palindrome)"]
    Tree["algodat.tree<br/>(TreeNode, BinaryTree, BinarySearchTree, HeapTree)"]
    Graph["algodat.graph<br/>(Edge, Graph, CycleDetection, MST, Dijkstra)"]

    Demo --> LL
    Demo --> Sort
    Demo --> Stack
    Demo --> Queue
    Demo --> Tree
    Demo --> Graph

    Sort --> LL
    Stack --> LL
    Queue --> LL
    Queue --> Stack
```

**Design Principles:**
- **Zero External Dependencies:** Built exclusively on the Java 17+ standard library (`java.util.*`).
- **Composition Over Duplication:** `LinkedStack`, `LinkedQueue`, and `DoublyLinkedQueue` reuse `algodat.linkedlist` rather than redefining private node classes.
- **Explicit Contracts & Guards:** Fail-fast exceptions (`IllegalArgumentException`, `IllegalStateException`, `IndexOutOfBoundsException`, `ArithmeticException`) replace silent console-only error returns.
- **Cross-Package Encapsulation:** Abstract `LinkedList` exposes `getHead`/`setHead`/`getTail`/`setTail` so `algodat.sorting` can relink nodes directly while keeping circular list invariants intact.

## 3. Big-O Complexity Summary Matrix

| Module | Structure / Algorithm | Key Op Time | Search / Lookup | Worst-Case Space |
| --- | --- | --- | --- | --- |
| Linked List | `SinglyLinkedList` | Head/tail add & head remove: O(1); tail remove: O(n) | O(n) | O(n) |
| Linked List | `CircularSinglyLinkedList` | Head/tail add & head remove: O(1); tail remove: O(n) | O(n) | O(n) |
| Linked List | `DoublyLinkedList` | Ends: O(1); interior ops: O(n/2) | O(n) | O(n) |
| Linked List | `CircularDoublyLinkedList` | Ends: O(1); interior ops: O(n/2) | O(n) | O(n) |
| Sorting | `BubbleSort` | Best O(n), Avg/Worst O(n²) | — | O(1) |
| Sorting | `SelectionSort` | Best/Avg/Worst O(n²) | — | O(1) |
| Sorting | `InsertionSort` | Best O(n), Avg/Worst O(n²) | — | O(1) |
| Sorting | `MergeSort` | Best/Avg/Worst O(n log n) | — | O(log n) list / O(n) array |
| Sorting | `QuickSort` | Best/Avg O(n log n), Worst O(n²) | — | O(log n)–O(n) |
| Sorting | `ShellSort` (array bonus) | Avg ~O(n^1.3–n^1.5), Worst O(n²) | — | O(1) |
| Sorting | `HeapSort` (array bonus) | Best/Avg/Worst O(n log n) | — | O(1) |
| Stack | `ArrayStack` / `LinkedStack` | `push`/`pop`/`peek`: O(1) | O(n) | O(cap) / O(n) |
| Stack | `InfixToPostfix` | Convert / balance / eval: O(n) | — | O(n) |
| Queue | `CircularArrayQueue` / `LinkedQueue` / `DoublyLinkedQueue` | `enqueue`/`dequeue`/`peek`: O(1) | — | O(cap) / O(n) |
| Queue | `PriorityQueue` (binary min-heap) | `enqueue`/`dequeue`: O(log n), `peek`: O(1) | — | O(n) |
| Tree | `BinaryTree` | Level-order insert: O(n), traversals: O(n) | O(n) | O(n) |
| Tree | `BinarySearchTree` | Insert/delete/min/max: O(log n) avg, O(n) worst | O(log n) / O(n) | O(n) |
| Tree | `HeapTree` | `insert`/`extractRoot`: O(log n), `buildHeap`: O(n), `peek`: O(1) | — | O(n) |
| Graph | `Graph` (BFS / DFS) | O(V + E) | — | O(V + E) |
| Graph | `CycleDetection` | O(V + E) | — | O(V) |
| Graph | `MST.kruskal` | O(E log E) | — | O(V + E) |
| Graph | `MST.prim` | O((V + E) log V) | — | O(V + E) |
| Graph | `Dijkstra.shortestPath` | O((V + E) log V) | — | O(V + E) |

## 4. Testing & Evaluation Matrix

| Verification Check | Scope | Expected | Status |
| --- | --- | --- | --- |
| Clean Compilation | `javac -Xlint:all --release 17 -d out` on all `src/**/*.java` | 0 errors, 0 warnings | **PASS** (0 errors, 0 warnings) |
| Full Demo Suite | `java -cp out algodat.demo.AllDemos` | All assertions pass | **PASS** |
| Circular Invariants | `CSLL` & `CDLL` before/after insert, remove, sort | `tail.next == head` (& `head.prev == tail`) | **PASS** |
| Sorting Matrix | All 5 sorts on random, descending, ascending, signed, duplicates, single, empty, circular | Sorted & tail pointer valid | **PASS** |
| Tree Operations | `BinaryTree`, `BST` (leaf/1-child/2-child delete), Min/Max `HeapTree` (`buildHeap`) | Ordered outputs & exact invariants | **PASS** |
| Graph Suite | 4-mode `addEdge` guards, cycle detection (directed/self-loop/parallel), MST Kruskal == Prim, Dijkstra guards & paths | Exact agreement & guards triggered | **PASS** (Kruskal == Prim == 20) |
| JAR Packaging | `jar cf out/algodat.jar -C out .` + run `GraphDemo` from JAR | Runs cleanly, no nested `.jar` | **PASS** (0 nested `.jar`) |
| Repo Hygiene | Relative Markdown links + stray `.class` scan outside `out/` | 0 broken links, 0 stray `.class` | **PASS** (87 links checked, 0 broken, 0 stray `.class`) |

## 5. Packaging & Distribution

To produce a standalone zero-dependency library JAR without nesting a previous JAR inside itself:

```powershell
# PowerShell
if (Test-Path out/algodat.jar) { Remove-Item out/algodat.jar }
jar cf out/algodat.jar -C out .
java -cp out/algodat.jar algodat.demo.AllDemos
```

```bash
# Bash
rm -f out/algodat.jar
jar cf out/algodat.jar -C out .
java -cp out/algodat.jar algodat.demo.AllDemos
```

---

Prev: [ Graph ](GRAPH.md) | [ Home ](../README.md) | Next: [ Home ](../README.md)
