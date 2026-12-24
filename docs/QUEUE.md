[ Home ](../README.md) | [ LinkedList ](LINKED_LIST.md) | [ Sorting ](SORTING.md) | [ Stack ](STACK.md) | **[ Queue ]** | [ Tree ](TREE.md) | [ Graph ](GRAPH.md) | [ Report ](TECHNICAL_REPORT.md)

---

# Module: `algodat.queue`

FIFO Queue ADT interface, array/linked/doubly-linked queue implementations, binary-heap Priority Queue, and palindrome utility.

## Overview

| Type | Kind | Backing Structure | Notes |
| --- | --- | --- | --- |
| `Queue` | Interface | — | Unified FIFO ADT contract |
| `CircularArrayQueue` | Class | Fixed-capacity circular `int[]` | Modular index wraparound; overflow/underflow guards |
| `LinkedQueue` | Class | Composes `algodat.linkedlist.SinglyLinkedList` | Unbounded; O(1) `enqueue`/`dequeue`/`peek` |
| `DoublyLinkedQueue` | Class | Composes `algodat.linkedlist.DoublyLinkedList` | Unbounded FIFO + deque helpers (`enqueueFront`, `dequeueRear`, `peekRear`) |
| `PriorityNode` | Class | Comparable `(value, priority)` pair | Lower priority number = higher urgency |
| `PriorityQueue` | Class | Dynamic binary min-heap of `PriorityNode[]` | Auto-resizing; O(log n) `enqueue`/`dequeue` |
| `PalindromeChecker` | Utility Class | Uses `LinkedStack` + `LinkedQueue` | Preserved from original repository (case- & space-insensitive) |

## API Reference

| Class / Interface | Method Signature | Description |
| --- | --- | --- |
| `Queue` | `enqueue(int value)`, `dequeue()`, `peek()` | Standard FIFO operations |
| `Queue` | `isEmpty()`, `size()`, `clear()`, `printQueue()` | Queries, reset, and display |
| `CircularArrayQueue` | `CircularArrayQueue(int capacity)`, `getCapacity()`, `isFull()` | Fixed-capacity ring buffer controls |
| `DoublyLinkedQueue` | `enqueueFront(int)`, `dequeueRear()`, `peekRear()` | Double-ended queue extensions |
| `PriorityNode` | `PriorityNode(int value, int priority)`, `getValue()`, `getPriority()`, `compareTo(PriorityNode)` | Priority queue item |
| `PriorityQueue` | `PriorityQueue()`, `PriorityQueue(int initialCapacity)` | Dynamic min-heap constructors |
| `PriorityQueue` | `enqueue(int value, int priority)`, `enqueue(PriorityNode node)` | Insert item into min-heap |
| `PriorityQueue` | `peek()`, `peekPriority()`, `peekNode()`, `dequeue()`, `dequeueNode()` | Inspect or extract minimum-priority entry |
| `PriorityQueue` | `isEmpty()`, `size()`, `clear()`, `printQueue()` | State queries, reset, display |
| `PalindromeChecker` | `isPalindrome(String text)` | Returns `true` if `text` reads the same forward and backward |

## Time & Space Complexity

| Operation | `CircularArrayQueue` | `LinkedQueue` | `DoublyLinkedQueue` | `PriorityQueue` |
| --- | --- | --- | --- | --- |
| `enqueue` | O(1) | O(1) | O(1) | O(log n) amortized |
| `dequeue` | O(1) | O(1) | O(1) | O(log n) |
| `peek` | O(1) | O(1) | O(1) | O(1) |
| `clear` | O(1) | O(1) | O(1) | O(n) |
| Space Complexity | O(capacity) | O(n) | O(n) | O(n) |

## Usage Example

```java
import algodat.queue.PalindromeChecker;
import algodat.queue.PriorityQueue;

PriorityQueue pq = new PriorityQueue();
pq.enqueue(100, 3);
pq.enqueue(200, 1);
pq.enqueue(300, 2);
System.out.println(pq.dequeue()); // 200 (priority 1)

System.out.println(PalindromeChecker.isPalindrome("kasur rusak")); // true
```

## Run Demo

```bash
java -cp out algodat.demo.QueueDemo
```

### Sample Output

```text
========================================
DEMO: QUEUE MODULE
========================================

--- 1. CircularArrayQueue (implements Queue) ---
peek=10, dequeue=10
[20, 30, 40, 50, 60] (front=20, rear=60, size=5)
isFull=true
Overflow guard OK: Queue overflow: cannot enqueue 70 (capacity=5)
After clear -> isEmpty=true

--- 2. LinkedQueue (via SinglyLinkedList) ---
(front) [1 -> 2 -> 3] (rear, size=3)
dequeue=1
(front) [2 -> 3] (rear, size=2)

--- 3. DoublyLinkedQueue (via DoublyLinkedList) ---
(front) [50 <-> 100 <-> 200] (rear, size=3)
dequeue=50, dequeueRear=200
(front) [100] (rear, size=1)

--- 4. PriorityQueue (Min-Heap of PriorityNode) ---
[(400, p=0), (200, p=1), (300, p=2), (100, p=3)] (size=4)
Drain order: (400, p=0) (200, p=1) (300, p=2) (100, p=3)

--- 5. PalindromeChecker ---
  katak          -> true
  kasur rusak    -> true
  Race Car       -> true
  algodat        -> false
```

---

Prev: [ Stack ](STACK.md) | [ Home ](../README.md) | Next: [ Tree ](TREE.md)
