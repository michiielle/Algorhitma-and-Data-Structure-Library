[ Home ](../README.md) | **[ LinkedList ]** | [ Sorting ](SORTING.md) | [ Stack ](STACK.md) | [ Queue ](QUEUE.md) | [ Tree ](TREE.md) | [ Graph ](GRAPH.md) | [ Report ](TECHNICAL_REPORT.md)

---

# Module: `algodat.linkedlist`

Node-based linear and circular linked list implementations sharing clean abstractions.

## Overview

| Class | Base / Node Type | Key Characteristics |
| --- | --- | --- |
| `Node` | Standalone | Singly linked integer node (`data`, `next`) |
| `DoubleNode` | Standalone | Doubly linked integer node (`data`, `prev`, `next`) |
| `LinkedList` | Abstract ADT | Exposes `head`, `tail`, `length`, `getHead/setHead/getTail/setTail`, `getLength`, `isEmpty`, CRUD contract |
| `SinglyLinkedList` | `extends LinkedList` | Linear list with `head`/`tail`, O(1) `addFirst`/`addLast`/`removeFirst` |
| `CircularSinglyLinkedList` | `extends LinkedList` | Maintains `tail.next == head`; uses `do-while` traversal |
| `DoublyLinkedList` | Uses `DoubleNode` | O(1) head/tail ops, O(n/2) bidirectional `get`/`set`/`insert`/`remove`, `printReverse` |
| `CircularDoublyLinkedList` | `extends DoublyLinkedList` | Maintains `tail.next == head` and `head.prev == tail`; `do-while` traversal |
| `DummyLinkedList` | Uses `Node` | Sentinel dummy-head list with cursor (preserved from original repository) |

## API Reference

| Class | Method / Signature | Description |
| --- | --- | --- |
| `Node` | `Node(int data)`, `Node(int data, Node next)` | Construct singly linked node |
| `Node` | `getData()`, `setData(int)`, `getNext()`, `setNext(Node)` | Field accessors & mutators |
| `DoubleNode` | `DoubleNode(int data)`, `DoubleNode(int data, DoubleNode prev, DoubleNode next)` | Construct doubly linked node |
| `DoubleNode` | `getData()`, `setData(int)`, `getNext()`, `setNext(DoubleNode)`, `getPrev()`, `setPrev(DoubleNode)` | Field accessors & mutators |
| `LinkedList` | `getHead()`, `setHead(Node)`, `getTail()`, `setTail(Node)`, `getLength()`, `isEmpty()` | Cross-package structural accessors (used by `algodat.sorting`) |
| `LinkedList` | `retrieveHead()` | Returns `head.data` or throws `IllegalStateException` if empty |
| `SinglyLinkedList` / `CircularSinglyLinkedList` | `addFirst(int)`, `addLast(int)`, `insert(int idx, int val)` | Insert elements at head, tail, or arbitrary index |
| `SinglyLinkedList` / `CircularSinglyLinkedList` | `get(int idx)`, `set(int idx, int val)`, `search(int val)`, `swap(int i, int j)` | Index read/write, value lookup, value swap |
| `SinglyLinkedList` / `CircularSinglyLinkedList` | `removeFirst()`, `removeLast()`, `remove(int idx)`, `clear()`, `printList()` | Delete elements, reset, display |
| `CircularSinglyLinkedList` | `isValidCircular()`, `printCycles(int cycles)` | Verify `tail.next == head` and print repeated passes |
| `DoublyLinkedList` / `CircularDoublyLinkedList` | `addFirst(int)`, `addLast(int)`, `insert(int idx, int val)`, `get(int idx)`, `set(int idx, int val)` | O(1) ends, O(n/2) bidirectional interior access |
| `DoublyLinkedList` / `CircularDoublyLinkedList` | `removeFirst()`, `removeLast()`, `remove(int idx)`, `search(int val)`, `swap(int i, int j)`, `clear()` | Removal, lookup, swap, reset |
| `DoublyLinkedList` / `CircularDoublyLinkedList` | `printList()`, `printReverse()` | Forward & backward traversal output |
| `DoublyLinkedList` | `printEvenIndices()`, `printEvenThenPrevious()` | Preserved helpers from original repo |
| `CircularDoublyLinkedList` | `isValidCircular()`, `printCycles(int cycles)` | Verify both circular invariants and print passes |
| `DummyLinkedList` | `resetCurrent()`, `insertNext(int)`, `deleteNext()`, `getLength()`, `isEmpty()`, `printList()` | Cursor-based sentinel list operations |

## Time & Space Complexity

| Operation | `SinglyLinkedList` | `CircularSinglyLinkedList` | `DoublyLinkedList` | `CircularDoublyLinkedList` |
| --- | --- | --- | --- | --- |
| `addFirst` / `addLast` | O(1) | O(1) | O(1) | O(1) |
| `removeFirst` | O(1) | O(1) | O(1) | O(1) |
| `removeLast` | O(n) | O(n) | O(1) | O(1) |
| `get` / `set` / `insert` / `remove` (interior) | O(n) | O(n) | O(n/2) | O(n/2) |
| `search` | O(n) | O(n) | O(n) | O(n) |
| `printList` / `printReverse` | O(n) / — | O(n) / — | O(n) / O(n) | O(n) / O(n) |
| Space Complexity | O(n) | O(n) | O(n) | O(n) |

## Usage Example

```java
import algodat.linkedlist.CircularDoublyLinkedList;
import algodat.linkedlist.SinglyLinkedList;

SinglyLinkedList sll = new SinglyLinkedList(new int[]{10, 20, 30});
sll.addFirst(5);
sll.insert(2, 15);
sll.printList(); // [5 -> 10 -> 15 -> 20 -> 30] (length=5, tail=30)

CircularDoublyLinkedList cdll = new CircularDoublyLinkedList(new int[]{1, 2, 3});
System.out.println(cdll.isValidCircular()); // true
cdll.printReverse(); // [3 <-> 2 <-> 1 <-> (tail:3)] (reverse, length=3)
```

## Run Demo

```bash
java -cp out algodat.demo.LinkedListDemo
```

### Sample Output

```text
========================================
DEMO: LINKED LIST MODULE
========================================

--- 1. SinglyLinkedList ---
Empty? true, length=0
Empty removeFirst guard OK: Cannot removeFirst from an empty SinglyLinkedList.
[5 -> 10 -> 15 -> 20] (length=4, tail=20)
get(1)=12, search(15)=2
[20 -> 12 -> 15 -> 5] (length=4, tail=5)
retrieveHead=20
removeFirst=20, removeLast=5, remove(1)=15
[12] (length=1, tail=12)

--- 2. CircularSinglyLinkedList ---
[0 -> 1 -> 99 -> 2 -> 3 -> (head:0)] (length=5)
isValidCircular=true
Cycle 1 : [0 -> 1 -> 99 -> 2 -> 3]
Cycle 2 : [0 -> 1 -> 99 -> 2 -> 3]
search(99)=2, get(2)=99
[1 -> 2 -> (head:1)] (length=2)
isValidCircular after removals=true

--- 3. DoublyLinkedList (O(n/2) bidirectional) ---
[5 <-> 10 <-> 20 <-> 30 <-> 35 <-> 40 <-> 50] (length=7)
[50 <-> 40 <-> 35 <-> 30 <-> 20 <-> 10 <-> 5] (reverse, length=7)
get(1)=10, get(5)=40
[5 <-> 10 <-> 20 <-> 30 <-> 45 <-> 50] (length=6)
Even index : [5, 20, 45]
Even+Prev  : [5, 20, 10, 45, 30]

--- 4. CircularDoublyLinkedList ---
[50 <-> 100 <-> 150 <-> 200 <-> 300 <-> (head:50)] (length=5)
[300 <-> 200 <-> 150 <-> 100 <-> 50 <-> (tail:300)] (reverse, length=5)
Cycle 1 : [50 <-> 100 <-> 150 <-> 200 <-> 300]
Cycle 2 : [50 <-> 100 <-> 150 <-> 200 <-> 300]
isValidCircular=true
[100 <-> 150 <-> 200 <-> (head:100)] (length=3)
isValidCircular after removals=true

--- 5. DummyLinkedList (Sentinel) ---
(dummy) -> [1 -> 2 -> 3] (length=3)
deleteNext=1
(dummy) -> [2 -> 3] (length=2)
```

---

Prev: [ Home ](../README.md) | [ Home ](../README.md) | Next: [ Sorting ](SORTING.md)
