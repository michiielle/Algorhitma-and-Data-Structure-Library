**[ Home ]** | [ LinkedList ](docs/LINKED_LIST.md) | [ Sorting ](docs/SORTING.md) | [ Stack ](docs/STACK.md) | [ Queue ](docs/QUEUE.md) | [ Tree ](docs/TREE.md) | [ Graph ](docs/GRAPH.md) | [ Report ](docs/TECHNICAL_REPORT.md)

---

# Java 17+ Algorithms & Data Structures Library

![Java](https://img.shields.io/badge/Java-17%2B-orange)
![Dependencies](https://img.shields.io/badge/Dependencies-Zero-brightgreen)
![Packages](https://img.shields.io/badge/Packages-7-blue)
![Build](https://img.shields.io/badge/Build-javac%20%2B%20jar-informational)

A clean, modular, zero-dependency Java 17+ library implementing foundational Data Structures and Algorithms under `src/algodat/`, upgraded and refactored from the original `MichelLibrary` repository.

## Module Index

| Package | Classes / Interfaces | Documentation | Demo Runner |
| --- | --- | --- | --- |
| `algodat.linkedlist` | `Node`, `DoubleNode`, `LinkedList` (abstract), `SinglyLinkedList`, `CircularSinglyLinkedList`, `DoublyLinkedList`, `CircularDoublyLinkedList`, `DummyLinkedList` | [LINKED_LIST.md](docs/LINKED_LIST.md) | `algodat.demo.LinkedListDemo` |
| `algodat.sorting` | `BubbleSort`, `SelectionSort`, `InsertionSort`, `MergeSort`, `QuickSort` (all support `LinkedList` + arrays), `ShellSort`, `HeapSort` (arrays) | [SORTING.md](docs/SORTING.md) | `algodat.demo.SortingDemo` |
| `algodat.stack` | `Stack` (interface), `ArrayStack`, `LinkedStack`, `InfixToPostfix` | [STACK.md](docs/STACK.md) | `algodat.demo.StackDemo` |
| `algodat.queue` | `Queue` (interface), `CircularArrayQueue`, `LinkedQueue`, `DoublyLinkedQueue`, `PriorityNode`, `PriorityQueue`, `PalindromeChecker` | [QUEUE.md](docs/QUEUE.md) | `algodat.demo.QueueDemo` |
| `algodat.tree` | `TreeNode`, `BinaryTree`, `BinarySearchTree`, `HeapTree` | [TREE.md](docs/TREE.md) | `algodat.demo.TreeDemo` |
| `algodat.graph` | `Edge`, `Graph`, `CycleDetection`, `MST`, `Dijkstra` | [GRAPH.md](docs/GRAPH.md) | `algodat.demo.GraphDemo` |
| `algodat.demo` | `LinkedListDemo`, `SortingDemo`, `StackDemo`, `QueueDemo`, `TreeDemo`, `GraphDemo`, `AllDemos` | [TECHNICAL_REPORT.md](docs/TECHNICAL_REPORT.md) | `algodat.demo.AllDemos` |

> **Audit Note:** The source `MichelLibrary` repository did not contain introductory `oop` classes or entity models (such as `Book`), so no `algodat.oop` package was fabricated. All existing bonus algorithms (`ShellSort`, `HeapSort`, `DummyLinkedList`, `PalindromeChecker`, `ArrayStack`, `CircularArrayQueue`, `printEvenIndices`, `printEvenThenPrevious`) were preserved.

## Directory Structure

```text
.
├── .gitignore
├── README.md
├── docs/
│   ├── LINKED_LIST.md
│   ├── SORTING.md
│   ├── STACK.md
│   ├── QUEUE.md
│   ├── TREE.md
│   ├── GRAPH.md
│   └── TECHNICAL_REPORT.md
└── src/
    └── algodat/
        ├── linkedlist/
        │   ├── Node.java
        │   ├── DoubleNode.java
        │   ├── LinkedList.java
        │   ├── SinglyLinkedList.java
        │   ├── CircularSinglyLinkedList.java
        │   ├── DoublyLinkedList.java
        │   ├── CircularDoublyLinkedList.java
        │   └── DummyLinkedList.java
        ├── sorting/
        │   ├── BubbleSort.java
        │   ├── SelectionSort.java
        │   ├── InsertionSort.java
        │   ├── MergeSort.java
        │   ├── QuickSort.java
        │   ├── ShellSort.java
        │   └── HeapSort.java
        ├── stack/
        │   ├── Stack.java
        │   ├── ArrayStack.java
        │   ├── LinkedStack.java
        │   └── InfixToPostfix.java
        ├── queue/
        │   ├── Queue.java
        │   ├── CircularArrayQueue.java
        │   ├── LinkedQueue.java
        │   ├── DoublyLinkedQueue.java
        │   ├── PriorityNode.java
        │   ├── PriorityQueue.java
        │   └── PalindromeChecker.java
        ├── tree/
        │   ├── TreeNode.java
        │   ├── BinaryTree.java
        │   ├── BinarySearchTree.java
        │   └── HeapTree.java
        ├── graph/
        │   ├── Edge.java
        │   ├── Graph.java
        │   ├── CycleDetection.java
        │   ├── MST.java
        │   └── Dijkstra.java
        └── demo/
            ├── LinkedListDemo.java
            ├── SortingDemo.java
            ├── StackDemo.java
            ├── QueueDemo.java
            ├── TreeDemo.java
            ├── GraphDemo.java
            └── AllDemos.java
```

## Quick Start

### PowerShell (Windows)

```powershell
# Compile all sources into out/
javac -d out (Get-ChildItem -Recurse src -Filter *.java | ForEach-Object { $_.FullName })

# Run all demos sequentially
java -cp out algodat.demo.AllDemos

# Run a single demo (e.g., GraphDemo)
java -cp out algodat.demo.GraphDemo

# Package into a JAR (avoiding nested jars)
jar cf out/algodat.jar -C out .

# Run from the JAR
java -cp out/algodat.jar algodat.demo.AllDemos
```

### Bash (Linux / macOS)

```bash
# Compile all sources into out/
javac -d out $(find src -name "*.java")

# Run all demos sequentially
java -cp out algodat.demo.AllDemos

# Run a single demo (e.g., GraphDemo)
java -cp out algodat.demo.GraphDemo

# Package into a JAR (avoiding nested jars)
jar cf out/algodat.jar -C out .

# Run from the JAR
java -cp out/algodat.jar algodat.demo.AllDemos
```

<details>
<summary><b>Sample Output (<code>AllDemos</code> Summary)</b></summary>

```text
########################################
#   ALGODAT JAVA 17+ FULL DEMO SUITE   #
########################################

- LinkedListDemo : Singly, CircularSingly (isValidCircular=true), Doubly (O(n/2)), CircularDoubly (isValidCircular=true), DummyLinkedList — OK
- SortingDemo    : Bubble, Selection, Insertion, Merge, Quick (all 7 datasets + circular invariant), ShellSort & HeapSort — OK
- StackDemo      : ArrayStack (overflow guard OK), LinkedStack, InfixToPostfix (eval=-9, slide=7, 2^3^2=512) — OK
- QueueDemo      : CircularArrayQueue (overflow guard OK), LinkedQueue, DoublyLinkedQueue, PriorityQueue, PalindromeChecker — OK
- TreeDemo       : BinaryTree (4 traversals), BinarySearchTree (leaf/1-child/2-child delete), Min/Max HeapTree (buildHeap) — OK
- GraphDemo      : 4-mode addEdge guards, CycleDetection (DAG/cycle/self-loop/parallel), Kruskal == Prim == 20, Dijkstra + guards — OK

########################################
#   ALL DEMOS COMPLETED SUCCESSFULLY   #
########################################
```

Full per-module console outputs are embedded in each module's documentation tab (`docs/*.md`).

</details>

---

Prev: [ Report ](docs/TECHNICAL_REPORT.md) | [ Home ](README.md) | Next: [ LinkedList ](docs/LINKED_LIST.md)
