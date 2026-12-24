[ Home ](../README.md) | [ LinkedList ](LINKED_LIST.md) | [ Sorting ](SORTING.md) | [ Stack ](STACK.md) | [ Queue ](QUEUE.md) | **[ Tree ]** | [ Graph ](GRAPH.md) | [ Report ](TECHNICAL_REPORT.md)

---

# Module: `algodat.tree`

Hierarchical tree data structures supporting level-order Binary Trees, Binary Search Trees, and configurable Min/Max Array Heaps.

## Overview

| Class | Representation | Ordering / Structure | Traversals |
| --- | --- | --- | --- |
| `TreeNode` | Linked (`data`, `left`, `right`) | Building block for `BinaryTree` & `BinarySearchTree` | — |
| `BinaryTree` | Linked `TreeNode` | Level-order insertion (stays complete) | Pre, In, Post, Level-Order |
| `BinarySearchTree` | `extends BinaryTree` | `left < node < right`; duplicates ignored | Pre, In, Post, Level-Order |
| `HeapTree` | Dynamic `int[]` | Configurable Min-Heap or Max-Heap + O(n) `buildHeap` | Pre, In, Post, Level-Order |

## API Reference

| Class | Method Signature | Description |
| --- | --- | --- |
| `TreeNode` | `TreeNode(int data)`, `getData/setData`, `getLeft/setLeft`, `getRight/setRight` | Tree node accessors & mutators |
| `BinaryTree` | `insert(int value)`, `search(int value)`, `clear()`, `isEmpty()`, `getRoot()` | Level-order insert, BFS search, state |
| `BinaryTree` | `countNodes()`, `height()`, `edgeHeight()` | Node count, level height (empty=0), edge height (empty=-1) |
| `BinaryTree` | `isStrictBinary()`, `isFullBinary()`, `isCompleteBinary()` | Structural classification checks |
| `BinaryTree` | `preOrder()`, `inOrder()`, `postOrder()`, `levelOrder()` | All 4 traversals |
| `BinarySearchTree` | `insert(int value)`, `search(int value)` | BST-ordered insert & O(h) search |
| `BinarySearchTree` | `findMin()`, `findMax()` | Extreme value queries (throws if empty) |
| `BinarySearchTree` | `delete(int value)` | Removes leaf, 1-child, or 2-children (inorder successor); returns `boolean` |
| `HeapTree` | `HeapTree(boolean isMaxHeap)`, `HeapTree(boolean isMaxHeap, int initialCapacity)` | Create Min-Heap (`false`) or Max-Heap (`true`) |
| `HeapTree` | `insert(int value)`, `peek()`, `extractRoot()`, `buildHeap(int[] values)` | Dynamic heap ops & Floyd's O(n) heapify |
| `HeapTree` | `isMaxHeap()`, `isEmpty()`, `size()`, `getCapacity()`, `clear()` | State & capacity queries |
| `HeapTree` | `preOrder()`, `inOrder()`, `postOrder()`, `levelOrder()` | All 4 index-based traversals |

## Time & Space Complexity

| Operation | `BinaryTree` | `BinarySearchTree` (Avg / Worst) | `HeapTree` |
| --- | --- | --- | --- |
| `insert` | O(n) | O(log n) / O(n) | O(log n) amortized |
| `search` | O(n) | O(log n) / O(n) | — |
| `findMin` / `findMax` / `peek` | — | O(log n) / O(n) | O(1) root only |
| `delete` / `extractRoot` | — | O(log n) / O(n) | O(log n) |
| `buildHeap` | — | — | O(n) |
| Traversals (all 4) | O(n) | O(n) | O(n) |
| Space Complexity | O(n) | O(n) | O(n) |

## Usage Example

```java
import algodat.tree.BinarySearchTree;
import algodat.tree.HeapTree;

BinarySearchTree bst = new BinarySearchTree();
for (int v : new int[]{50, 30, 70, 20, 40, 60, 80}) {
    bst.insert(v);
}
bst.delete(50); // replaces root with inorder successor (60)
bst.inOrder();  // 20 30 40 60 70 80

HeapTree minHeap = new HeapTree(false);
minHeap.buildHeap(new int[]{40, 15, 30, 5, 20});
System.out.println(minHeap.extractRoot()); // 5
```

## Run Demo

```bash
java -cp out algodat.demo.TreeDemo
```

### Sample Output

```text
========================================
DEMO: TREE MODULE
========================================

--- 1. BinaryTree (Level-Order Insert) ---
nodes=7, height=3, isComplete=true, isFull=true, isStrict=true
Pre-Order   : 1 2 4 5 3 6 7
In-Order    : 4 2 5 1 6 3 7
Post-Order  : 4 5 2 6 7 3 1
Level-Order : 1 2 3 4 5 6 7

--- 2. BinarySearchTree ---
Duplicate value 40 ignored.
nodes=7, height=3, edgeHeight=2, min=20, max=80
search(60)=true, search(99)=false
Pre-Order   : 50 30 20 40 70 60 80
In-Order    : 20 30 40 50 60 70 80
Post-Order  : 20 40 30 60 80 70 50
Level-Order : 50 30 70 20 40 60 80
Delete leaf (20) -> true
In-Order    : 30 40 50 60 70 80
Delete 1-child (30) -> true
In-Order    : 40 50 60 70 80
Delete 2-child root (50) -> true
In-Order    : 40 60 70 80
Level-Order : 60 40 70 80
Delete missing (999) -> false

--- 3. HeapTree (Min-Heap) ---
peek=5, size=7
Pre-Order   : 5 15 40 20 10 30 25
In-Order    : 40 15 20 5 30 10 25
Post-Order  : 40 20 15 30 25 10 5
Level-Order : 5 15 10 40 20 30 25
Extract order (min): 2 5 10 15 20 25 30 40

--- 4. HeapTree (Max-Heap) ---
peek=31, size=6, capacity=8
Level-Order : 31 19 27 3 8 12
Extract order (max): 31 27 19 12 8 3
```

---

Prev: [ Queue ](QUEUE.md) | [ Home ](../README.md) | Next: [ Graph ](GRAPH.md)
