[ Home ](../README.md) | [ LinkedList ](LINKED_LIST.md) | [ Sorting ](SORTING.md) | **[ Stack ]** | [ Queue ](QUEUE.md) | [ Tree ](TREE.md) | [ Graph ](GRAPH.md) | [ Report ](TECHNICAL_REPORT.md)

---

# Module: `algodat.stack`

LIFO Stack ADT interface, array and linked-list implementations, and expression parsing utilities.

## Overview

| Type | Kind | Backing Structure | Notes |
| --- | --- | --- | --- |
| `Stack` | Interface | — | Unified LIFO ADT contract |
| `ArrayStack` | Class | Fixed-capacity `int[]` | Throws `IllegalStateException` on overflow/underflow |
| `LinkedStack` | Class | Composes `algodat.linkedlist.SinglyLinkedList` | Unbounded; O(1) `push`/`pop`/`peek` |
| `InfixToPostfix` | Utility Class | Uses `LinkedStack` | Bracket checker, Shunting-yard converter, postfix evaluator |

## API Reference

| Class / Interface | Method Signature | Description |
| --- | --- | --- |
| `Stack` | `push(int value)` | Push element onto top of stack |
| `Stack` | `pop()` | Remove and return top element |
| `Stack` | `peek()` | Return top element without removing |
| `Stack` | `isEmpty()`, `size()`, `clear()` | State queries and reset |
| `Stack` | `search(int value)` | Zero-based distance from top, or `-1` if absent |
| `Stack` | `printStack()` | Print stack contents |
| `ArrayStack` | `ArrayStack(int capacity)` | Construct fixed-capacity stack |
| `ArrayStack` | `getCapacity()`, `isFull()` | Array-specific capacity inspection |
| `LinkedStack` | `LinkedStack()` | Construct unbounded stack backed by `SinglyLinkedList` |
| `InfixToPostfix` | `isBalancedParentheses(String expr)` | Validate `()`, `{}`, `[]` nesting |
| `InfixToPostfix` | `convert(String expr)` | Convert infix expression (supports `+ - * / ^`, multi-digit ints, parens) to postfix |
| `InfixToPostfix` | `evaluatePostfix(String expr)` | Evaluate space-separated postfix expression (guards division by zero) |

## Time & Space Complexity

| Operation | `ArrayStack` | `LinkedStack` |
| --- | --- | --- |
| `push` | O(1) | O(1) |
| `pop` | O(1) | O(1) |
| `peek` | O(1) | O(1) |
| `isEmpty` / `size` | O(1) | O(1) |
| `clear` | O(1) | O(1) |
| `search` | O(n) | O(n) |
| `InfixToPostfix.*` | — | O(n) time, O(n) space |
| Space Complexity | O(capacity) | O(n) |

## Usage Example

```java
import algodat.stack.InfixToPostfix;
import algodat.stack.LinkedStack;
import algodat.stack.Stack;

Stack stack = new LinkedStack();
stack.push(10);
stack.push(20);
System.out.println(stack.pop()); // 20

String postfix = InfixToPostfix.convert("6 - (2 + 3) * 3");
int result = InfixToPostfix.evaluatePostfix(postfix); // -9
```

## Run Demo

```bash
java -cp out algodat.demo.StackDemo
```

### Sample Output

```text
========================================
DEMO: STACK MODULE
========================================

--- 1. ArrayStack (implements Stack) ---
[10, 20, 30] (top=30, size=3)
peek=30, search(20)=1
isFull=true, capacity=4
Overflow guard OK: Stack overflow: cannot push 50 (capacity=4)
pop=40, pop=30
[10, 20, 100] (top=100, size=3)
After clear -> isEmpty=true

--- 2. LinkedStack (composes SinglyLinkedList) ---
(top) [35 -> 25 -> 15 -> 5] (size=4)
peek=35, search(15)=2, search(99)=-1
pop=35, pop=25
(top) [15 -> 5] (size=2)
After clear -> isEmpty=true

--- 3. InfixToPostfix & Bracket Validation ---
Balanced {x+(y-[a+b])} -> true
Balanced {x+(y-[a+b)} -> false
Infix   : 6 - (2 + 3) * 3
Postfix : 6 2 3 + 3 * -
Eval    : -9
Slide postfix (6 2 3 + - 3 8 2 / + *) = 7
Right-assoc power: 2 ^ 3 ^ 2 -> 2 3 2 ^ ^ = 512
```

---

Prev: [ Sorting ](SORTING.md) | [ Home ](../README.md) | Next: [ Queue ](QUEUE.md)
