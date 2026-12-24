package algodat.linkedlist;

/**
 * Singly linked list maintaining both {@code head} and {@code tail} pointers.
 * Supports O(1) {@code addFirst}, {@code addLast}, and {@code removeFirst}.
 */
public class SinglyLinkedList extends LinkedList {

    public SinglyLinkedList() {
        super();
    }

    public SinglyLinkedList(int initialValue) {
        super();
        appendInternal(initialValue);
    }

    public SinglyLinkedList(int[] values) {
        super();
        if (values != null) {
            for (int value : values) {
                appendInternal(value);
            }
        }
    }

    private void appendInternal(int value) {
        Node newNode = new Node(value);
        if (head == null) {
            head = tail = newNode;
        } else {
            tail.next = newNode;
            tail = newNode;
        }
        length++;
    }

    private Node nodeAt(int index) {
        if (index < 0 || index >= length) {
            throw new IndexOutOfBoundsException("Index out of bounds: " + index + " (length=" + length + ")");
        }
        Node current = head;
        for (int i = 0; i < index; i++) {
            current = current.next;
        }
        return current;
    }

    @Override
    public void addFirst(int value) {
        Node newNode = new Node(value, head);
        head = newNode;
        if (tail == null) {
            tail = newNode;
        }
        length++;
    }

    @Override
    public void addLast(int value) {
        Node newNode = new Node(value);
        if (isEmpty()) {
            head = tail = newNode;
        } else {
            tail.next = newNode;
            tail = newNode;
        }
        length++;
    }

    @Override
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
        Node prev = nodeAt(index - 1);
        Node newNode = new Node(value, prev.next);
        prev.next = newNode;
        length++;
    }

    @Override
    public int get(int index) {
        return nodeAt(index).data;
    }

    @Override
    public void set(int index, int value) {
        nodeAt(index).data = value;
    }

    @Override
    public int removeFirst() {
        if (isEmpty()) {
            throw new IllegalStateException("Cannot removeFirst from an empty SinglyLinkedList.");
        }
        int removed = head.data;
        head = head.next;
        if (head == null) {
            tail = null;
        }
        length--;
        return removed;
    }

    @Override
    public int removeLast() {
        if (isEmpty()) {
            throw new IllegalStateException("Cannot removeLast from an empty SinglyLinkedList.");
        }
        if (length == 1) {
            int removed = head.data;
            head = tail = null;
            length = 0;
            return removed;
        }
        Node prev = nodeAt(length - 2);
        int removed = tail.data;
        prev.next = null;
        tail = prev;
        length--;
        return removed;
    }

    @Override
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
        Node prev = nodeAt(index - 1);
        int removed = prev.next.data;
        prev.next = prev.next.next;
        length--;
        return removed;
    }

    @Override
    public int search(int value) {
        Node current = head;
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

    @Override
    public void swap(int index1, int index2) {
        if (index1 < 0 || index1 >= length || index2 < 0 || index2 >= length) {
            throw new IndexOutOfBoundsException("Swap index out of bounds: (" + index1 + ", " + index2 + ")");
        }
        if (index1 == index2) {
            return;
        }
        Node node1 = nodeAt(index1);
        Node node2 = nodeAt(index2);
        int temp = node1.data;
        node1.data = node2.data;
        node2.data = temp;
    }

    @Override
    public void clear() {
        head = null;
        tail = null;
        length = 0;
    }

    @Override
    public void printList() {
        System.out.print("[");
        Node current = head;
        while (current != null) {
            System.out.print(current.data);
            if (current.next != null) {
                System.out.print(" -> ");
            }
            current = current.next;
        }
        System.out.println("] (length=" + length
                + ", tail=" + (tail != null ? tail.data : "null") + ")");
    }
}
