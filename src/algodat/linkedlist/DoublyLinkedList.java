package algodat.linkedlist;

/**
 * Doubly linked list backed by {@link DoubleNode}.
 * Provides O(1) head/tail operations and O(n/2) bidirectional {@code get},
 * {@code set}, {@code insert}, and {@code remove}.
 */
public class DoublyLinkedList {
    protected DoubleNode head;
    protected DoubleNode tail;
    protected int length;

    public DoublyLinkedList() {
        this.head = null;
        this.tail = null;
        this.length = 0;
    }

    public DoublyLinkedList(int[] values) {
        this();
        if (values != null) {
            for (int value : values) {
                DoubleNode newNode = new DoubleNode(value, tail, null);
                if (head == null) {
                    head = tail = newNode;
                } else {
                    tail.next = newNode;
                    tail = newNode;
                }
                length++;
            }
        }
    }

    public DoubleNode getHead() {
        return head;
    }

    public DoubleNode getTail() {
        return tail;
    }

    public int getLength() {
        return length;
    }

    public boolean isEmpty() {
        return length == 0 || head == null;
    }

    /**
     * Walks from {@code head} when {@code index < length / 2}, else from {@code tail}.
     */
    protected DoubleNode nodeAt(int index) {
        if (index < 0 || index >= length) {
            throw new IndexOutOfBoundsException("Index out of bounds: " + index + " (length=" + length + ")");
        }
        if (index < length / 2) {
            DoubleNode current = head;
            for (int i = 0; i < index; i++) {
                current = current.next;
            }
            return current;
        }
        DoubleNode current = tail;
        for (int i = length - 1; i > index; i--) {
            current = current.prev;
        }
        return current;
    }

    public void addFirst(int value) {
        DoubleNode newNode = new DoubleNode(value, null, head);
        if (isEmpty()) {
            head = tail = newNode;
        } else {
            head.prev = newNode;
            head = newNode;
        }
        length++;
    }

    public void addLast(int value) {
        DoubleNode newNode = new DoubleNode(value, tail, null);
        if (isEmpty()) {
            head = tail = newNode;
        } else {
            tail.next = newNode;
            tail = newNode;
        }
        length++;
    }

    public void insert(int index, int value) {
        if (index < 0 || index > length) {
            throw new IndexOutOfBoundsException("Insert index out of bounds: " + index + " (length=" + length + ")");
        }
        if (index == 0) {
            addFirst(value);
            return;
        }
        if (index == length) {
            addLast(value);
            return;
        }
        DoubleNode target = nodeAt(index);
        DoubleNode prevNode = target.prev;
        DoubleNode newNode = new DoubleNode(value, prevNode, target);
        prevNode.next = newNode;
        target.prev = newNode;
        length++;
    }

    public int get(int index) {
        return nodeAt(index).data;
    }

    public void set(int index, int value) {
        nodeAt(index).data = value;
    }

    public int removeFirst() {
        if (isEmpty()) {
            throw new IllegalStateException("Cannot removeFirst from an empty DoublyLinkedList.");
        }
        int removed = head.data;
        if (length == 1) {
            head = tail = null;
        } else {
            head = head.next;
            head.prev = null;
        }
        length--;
        return removed;
    }

    public int removeLast() {
        if (isEmpty()) {
            throw new IllegalStateException("Cannot removeLast from an empty DoublyLinkedList.");
        }
        int removed = tail.data;
        if (length == 1) {
            head = tail = null;
        } else {
            tail = tail.prev;
            tail.next = null;
        }
        length--;
        return removed;
    }

    public int remove(int index) {
        if (index < 0 || index >= length) {
            throw new IndexOutOfBoundsException("Remove index out of bounds: " + index + " (length=" + length + ")");
        }
        if (index == 0) {
            return removeFirst();
        }
        if (index == length - 1) {
            return removeLast();
        }
        DoubleNode target = nodeAt(index);
        target.prev.next = target.next;
        target.next.prev = target.prev;
        length--;
        return target.data;
    }

    public int search(int value) {
        DoubleNode current = head;
        int index = 0;
        while (current != null) {
            if (current.data == value) {
                return index;
            }
            current = current.next;
            index++;
        }
        return -1;
    }

    public void swap(int index1, int index2) {
        if (index1 < 0 || index1 >= length || index2 < 0 || index2 >= length) {
            throw new IndexOutOfBoundsException("Swap index out of bounds: (" + index1 + ", " + index2 + ")");
        }
        if (index1 == index2) {
            return;
        }
        DoubleNode n1 = nodeAt(index1);
        DoubleNode n2 = nodeAt(index2);
        int tmp = n1.data;
        n1.data = n2.data;
        n2.data = tmp;
    }

    public void clear() {
        head = null;
        tail = null;
        length = 0;
    }

    public void printList() {
        System.out.print("[");
        DoubleNode current = head;
        while (current != null) {
            System.out.print(current.data);
            if (current.next != null) {
                System.out.print(" <-> ");
            }
            current = current.next;
        }
        System.out.println("] (length=" + length + ")");
    }

    public void printReverse() {
        System.out.print("[");
        DoubleNode current = tail;
        while (current != null) {
            System.out.print(current.data);
            if (current.prev != null) {
                System.out.print(" <-> ");
            }
            current = current.prev;
        }
        System.out.println("] (reverse, length=" + length + ")");
    }

    /**
     * Preserved helper from original repository: prints values at even indices.
     */
    public void printEvenIndices() {
        DoubleNode current = head;
        int index = 0;
        boolean first = true;
        System.out.print("Even index : [");
        while (current != null) {
            if (index % 2 == 0) {
                if (!first) {
                    System.out.print(", ");
                }
                System.out.print(current.data);
                first = false;
            }
            current = current.next;
            index++;
        }
        System.out.println("]");
    }

    /**
     * Preserved helper from original repository: prints even-indexed values followed by their predecessor.
     */
    public void printEvenThenPrevious() {
        DoubleNode current = head;
        int index = 0;
        boolean first = true;
        System.out.print("Even+Prev  : [");
        while (current != null) {
            if (index % 2 == 0) {
                if (!first) {
                    System.out.print(", ");
                }
                System.out.print(current.data);
                first = false;
                if (current.prev != null) {
                    System.out.print(", " + current.prev.data);
                }
            }
            current = current.next;
            index++;
        }
        System.out.println("]");
    }
}
