[ Home ](../README.md) | [ LinkedList ](LINKED_LIST.md) | **[ Sorting ]** | [ Stack ](STACK.md) | [ Queue ](QUEUE.md) | [ Tree ](TREE.md) | [ Graph ](GRAPH.md) | [ Report ](TECHNICAL_REPORT.md)

---

# Module: `algodat.sorting`

Comparison-based sorting algorithms operating directly on `algodat.linkedlist.LinkedList` nodes (using `getHead`/`setHead`/`getTail`/`setTail` cleanly across packages) plus preserved primitive array overloads.

## Overview

| Class | `LinkedList` Overload | Primitive Array Overloads | Stable | Preserves Circular Invariant |
| --- | --- | --- | --- | --- |
| `BubbleSort` | Yes (node relinking) | `int[]`, `long[]`, `double[]`, `float[]` | Yes | Yes |
| `SelectionSort` | Yes (node relinking) | `int[]`, `long[]`, `double[]`, `float[]` | No | Yes |
| `InsertionSort` | Yes (node relinking) | `int[]`, `long[]`, `double[]`, `float[]` | Yes | Yes |
| `MergeSort` | Yes (top-down split/merge) | `int[]`, `long[]`, `double[]`, `float[]` | Yes | Yes |
| `QuickSort` | Yes (3-way node partition) | `int[]`, `long[]`, `double[]`, `float[]` | Yes (list) / No (array) | Yes |
| `ShellSort` | — (bonus) | `int[]`, `long[]`, `double[]`, `float[]` | No | — |
| `HeapSort` | — (bonus) | `int[]`, `long[]`, `double[]`, `float[]` | No | — |

## API Reference

| Class | Method Signature | Description |
| --- | --- | --- |
| `BubbleSort` | `public static void sort(LinkedList list)` | Early-exit adjacent node-swapping bubble sort |
| `BubbleSort` | `public static void sort(int[] \| long[] \| double[] \| float[] arr)` | Array bubble sort |
| `SelectionSort` | `public static void sort(LinkedList list)` | Extracts minimum node sequentially into sorted chain |
| `SelectionSort` | `public static void sort(int[] \| long[] \| double[] \| float[] arr)` | Array selection sort |
| `InsertionSort` | `public static void sort(LinkedList list)` | Builds sorted chain one node at a time |
| `InsertionSort` | `public static void sort(int[] \| long[] \| double[] \| float[] arr)` | Array insertion sort |
| `MergeSort` | `public static void sort(LinkedList list)` | Slow/fast pointer split + linear-time node merge |
| `MergeSort` | `public static void sort(int[] \| long[] \| double[] \| float[] arr)` | Array merge sort |
| `QuickSort` | `public static void sort(LinkedList list)` | 3-way (`<`, `=`, `>`) node partition avoiding duplicate blow-up |
| `QuickSort` | `public static void sort(int[] \| long[] \| double[] \| float[] arr)` | Lomuto array quick sort |
| `ShellSort` | `public static void sort(int[] \| long[] \| double[] \| float[] arr)` | Diminishing-gap insertion sort (preserved bonus) |
| `HeapSort` | `public static void sort(int[] \| long[] \| double[] \| float[] arr)` | In-place max-heap sort (preserved bonus) |

## Time & Space Complexity

| Algorithm | Best | Average | Worst | Aux Space (List / Array) |
| --- | --- | --- | --- | --- |
| `BubbleSort` | O(n) | O(n²) | O(n²) | O(1) / O(1) |
| `SelectionSort` | O(n²) | O(n²) | O(n²) | O(1) / O(1) |
| `InsertionSort` | O(n) | O(n²) | O(n²) | O(1) / O(1) |
| `MergeSort` | O(n log n) | O(n log n) | O(n log n) | O(log n) stack / O(n) |
| `QuickSort` | O(n log n) | O(n log n) | O(n²) | O(log n)–O(n) stack / O(log n)–O(n) |
| `ShellSort` (array) | O(n log n) | O(n^1.3–n^1.5) | O(n²) | — / O(1) |
| `HeapSort` (array) | O(n log n) | O(n log n) | O(n log n) | — / O(1) |

## Usage Example

```java
import algodat.linkedlist.CircularSinglyLinkedList;
import algodat.linkedlist.SinglyLinkedList;
import algodat.sorting.MergeSort;
import algodat.sorting.QuickSort;

SinglyLinkedList list = new SinglyLinkedList(new int[]{14, 3, 28, 7, 14, 19, 1});
MergeSort.sort(list);
list.printList(); // [1 -> 3 -> 7 -> 14 -> 14 -> 19 -> 28] (length=7, tail=28)

CircularSinglyLinkedList circular = new CircularSinglyLinkedList(new int[]{9, 2, 5, 1});
QuickSort.sort(circular);
System.out.println(circular.isValidCircular()); // true
```

## Run Demo

```bash
java -cp out algodat.demo.SortingDemo
```

### Sample Output

```text
========================================
DEMO: SORTING MODULE
========================================

--- 1. LinkedList Sorts (SinglyLinkedList) ---
Random     : [14, 3, 28, 7, 14, 19, 1]
  Bubble    : [1, 3, 7, 14, 14, 19, 28] (OK)
  Selection : [1, 3, 7, 14, 14, 19, 28] (OK)
  Insertion : [1, 3, 7, 14, 14, 19, 28] (OK)
  Merge     : [1, 3, 7, 14, 14, 19, 28] (OK)
  Quick     : [1, 3, 7, 14, 14, 19, 28] (OK)
Descending : [9, 7, 5, 3, 1]
  Bubble    : [1, 3, 5, 7, 9] (OK)
  Selection : [1, 3, 5, 7, 9] (OK)
  Insertion : [1, 3, 5, 7, 9] (OK)
  Merge     : [1, 3, 5, 7, 9] (OK)
  Quick     : [1, 3, 5, 7, 9] (OK)
Ascending  : [2, 4, 6, 8, 10]
  Bubble    : [2, 4, 6, 8, 10] (OK)
  Selection : [2, 4, 6, 8, 10] (OK)
  Insertion : [2, 4, 6, 8, 10] (OK)
  Merge     : [2, 4, 6, 8, 10] (OK)
  Quick     : [2, 4, 6, 8, 10] (OK)
Signed     : [-8, 12, -15, 0, -8, 4]
  Bubble    : [-15, -8, -8, 0, 4, 12] (OK)
  Selection : [-15, -8, -8, 0, 4, 12] (OK)
  Insertion : [-15, -8, -8, 0, 4, 12] (OK)
  Merge     : [-15, -8, -8, 0, 4, 12] (OK)
  Quick     : [-15, -8, -8, 0, 4, 12] (OK)
AllSame    : [6, 6, 6, 6]
  Bubble    : [6, 6, 6, 6] (OK)
  Selection : [6, 6, 6, 6] (OK)
  Insertion : [6, 6, 6, 6] (OK)
  Merge     : [6, 6, 6, 6] (OK)
  Quick     : [6, 6, 6, 6] (OK)
Single     : [42]
  Bubble    : [42] (OK)
  Selection : [42] (OK)
  Insertion : [42] (OK)
  Merge     : [42] (OK)
  Quick     : [42] (OK)
Empty      : []
  Bubble    : [] (OK)
  Selection : [] (OK)
  Insertion : [] (OK)
  Merge     : [] (OK)
  Quick     : [] (OK)

--- 2. CircularSinglyLinkedList Sort Check ---
  Bubble    : [5, 10, 10, 20, 25, 35] (circular=true, OK)
  Selection : [5, 10, 10, 20, 25, 35] (circular=true, OK)
  Insertion : [5, 10, 10, 20, 25, 35] (circular=true, OK)
  Merge     : [5, 10, 10, 20, 25, 35] (circular=true, OK)
  Quick     : [5, 10, 10, 20, 25, 35] (circular=true, OK)

--- 3. Bonus Primitive Array Sorts (Shell & Heap) ---
  ShellSort : [1, 3, 7, 14, 14, 19, 28] (OK)
  HeapSort  : [1, 3, 7, 14, 14, 19, 28] (OK)
```

---

Prev: [ LinkedList ](LINKED_LIST.md) | [ Home ](../README.md) | Next: [ Stack ](STACK.md)
