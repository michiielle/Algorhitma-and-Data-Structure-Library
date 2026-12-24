package algodat.linkedlist;

/**
 * Circular doubly linked list maintaining both invariants whenever non-empty:
 * {@code tail.next == head} and {@code head.prev == tail}.
 * Supports O(1) head/tail operations and O(n/2) bidirectional access.
 */
public class CircularDoublyLinkedList extends DoublyLinkedList {

    public CircularDoublyLinkedList() {
        super();
    }

    public CircularDoublyLinkedList(int initialValue) {
        super();
        DoubleNode node = new DoubleNode(initialValue);
        head = tail = node;
        head.prev = tail;
        tail.next = head;
        length = 1;
    }

    public CircularDoublyLinkedList(int[] values) {
        super();
        if (values != null) {
            for (int value : values) {
                DoubleNode newNode = new DoubleNode(value);
                if (head == null) {
                    head = tail = newNode;
                    head.prev = tail;
                    tail.next = head;
                } else {
                    newNode.prev = tail;
                    newNode.next = head;
                    tail.next = newNode;
                    head.prev = newNode;
                    tail = newNode;
                }
                length++;
            }
        }
    }

    /**
     * Verifies both circular invariants ({@code tail.next == head} and {@code head.prev == tail}).
     */
    public boolean isValidCircular() {
        if (isEmpty()) {
            return head == null && tail == null && length == 0;
        }
        return tail != null && tail.next == head && head.prev == tail;
    }

    @Override
    public void addFirst(int value) {
        DoubleNode newNode = new DoubleNode(value);
        if (isEmpty()) {
            head = tail = newNode;
            head.prev = tail;
            tail.next = head;
        } else {
            newNode.next = head;
            newNode.prev = tail;
            head.prev = newNode;
            tail.next = newNode;
            head = newNode;
        }
        length++;
    }

    @Override
    public void addLast(int value) {
        DoubleNode newNode = new DoubleNode(value);
        if (isEmpty()) {
            head = tail = newNode;
            head.prev = tail;
            tail.next = head;
        } else {
            newNode.prev = tail;
            newNode.next = head;
            tail.next = newNode;
            head.prev = newNode;
            tail = newNode;
        }
        length++;
    }

    @Override
    public int removeFirst() {
        if (isEmpty()) {
            throw new IllegalStateException("Cannot removeFirst from an empty CircularDoublyLinkedList.");
        }
        int removed = head.data;
        if (length == 1) {
            head = tail = null;
        } else {
            head = head.next;
            head.prev = tail;
            tail.next = head;
        }
        length--;
        return removed;
    }

    @Override
    public int removeLast() {
        if (isEmpty()) {
            throw new IllegalStateException("Cannot removeLast from an empty CircularDoublyLinkedList.");
        }
        int removed = tail.data;
        if (length == 1) {
            head = tail = null;
        } else {
            tail = tail.prev;
            tail.next = head;
            head.prev = tail;
        }
        length--;
        return removed;
    }

    @Override
    public int search(int value) {
        if (isEmpty()) {
            return -1;
        }
        DoubleNode current = head;
        int index = 0;
        do {
            if (current.data == value) {
                return index;
            }
            current = current.next;
            index++;
        } while (current != head);
        return -1;
    }

    @Override
    public void printList() {
        if (isEmpty()) {
            System.out.println("[] (length=0)");
            return;
        }
        System.out.print("[");
        DoubleNode current = head;
        do {
            System.out.print(current.data);
            current = current.next;
            if (current != head) {
                System.out.print(" <-> ");
            }
        } while (current != head);
        System.out.println(" <-> (head:" + head.data + ")] (length=" + length + ")");
    }

    @Override
    public void printReverse() {
        if (isEmpty()) {
            System.out.println("[] (reverse, length=0)");
            return;
        }
        System.out.print("[");
        DoubleNode current = tail;
        do {
            System.out.print(current.data);
            current = current.prev;
            if (current != tail) {
                System.out.print(" <-> ");
            }
        } while (current != tail);
        System.out.println(" <-> (tail:" + tail.data + ")] (reverse, length=" + length + ")");
    }

    /**
     * Prints {@code cycles} full forward passes around the circular doubly linked list.
     */
    public void printCycles(int cycles) {
        if (isEmpty() || cycles <= 0) {
            System.out.println("[]");
            return;
        }
        for (int c = 1; c <= cycles; c++) {
            System.out.print("Cycle " + c + " : [");
            DoubleNode current = head;
            do {
                System.out.print(current.data);
                current = current.next;
                if (current != head) {
                    System.out.print(" <-> ");
                }
            } while (current != head);
            System.out.println("]");
        }
    }
}
