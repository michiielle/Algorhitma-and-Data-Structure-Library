package algodat.linkedlist;

/**
 * Circular singly linked list maintaining the invariant {@code tail.next == head}
 * whenever non-empty. Uses {@code do-while} traversal across all operations.
 */
public class CircularSinglyLinkedList extends LinkedList {

    public CircularSinglyLinkedList() {
        super();
    }

    public CircularSinglyLinkedList(int initialValue) {
        super();
        Node node = new Node(initialValue);
        head = tail = node;
        tail.next = head;
        length = 1;
    }

    public CircularSinglyLinkedList(int[] values) {
        super();
        if (values != null) {
            for (int value : values) {
                Node newNode = new Node(value);
                if (head == null) {
                    head = tail = newNode;
                    tail.next = head;
                } else {
                    tail.next = newNode;
                    tail = newNode;
                    tail.next = head;
                }
                length++;
            }
        }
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

    /**
     * Verifies the circular invariant {@code tail.next == head}.
     */
    public boolean isValidCircular() {
        if (isEmpty()) {
            return head == null && tail == null && length == 0;
        }
        return tail != null && tail.next == head;
    }

    @Override
    public void addFirst(int value) {
        Node newNode = new Node(value);
        if (isEmpty()) {
            head = tail = newNode;
            tail.next = head;
        } else {
            newNode.next = head;
            head = newNode;
            tail.next = head;
        }
        length++;
    }

    @Override
    public void addLast(int value) {
        Node newNode = new Node(value);
        if (isEmpty()) {
            head = tail = newNode;
            tail.next = head;
        } else {
            tail.next = newNode;
            tail = newNode;
            tail.next = head;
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
        prev.next = new Node(value, prev.next);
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
            throw new IllegalStateException("Cannot removeFirst from an empty CircularSinglyLinkedList.");
        }
        int removed = head.data;
        if (length == 1) {
            head = tail = null;
            length = 0;
        } else {
            head = head.next;
            tail.next = head;
            length--;
        }
        return removed;
    }

    @Override
    public int removeLast() {
        if (isEmpty()) {
            throw new IllegalStateException("Cannot removeLast from an empty CircularSinglyLinkedList.");
        }
        if (length == 1) {
            int removed = head.data;
            head = tail = null;
            length = 0;
            return removed;
        }
        Node prev = nodeAt(length - 2);
        int removed = tail.data;
        prev.next = head;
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
        if (isEmpty()) {
            return -1;
        }
        Node current = head;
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
        if (isEmpty()) {
            System.out.println("[] (length=0)");
            return;
        }
        System.out.print("[");
        Node current = head;
        do {
            System.out.print(current.data);
            current = current.next;
            if (current != head) {
                System.out.print(" -> ");
            }
        } while (current != head);
        System.out.println(" -> (head:" + head.data + ")] (length=" + length + ")");
    }

    /**
     * Prints the circular list repeated for {@code cycles} full passes.
     */
    public void printCycles(int cycles) {
        if (isEmpty() || cycles <= 0) {
            System.out.println("[]");
            return;
        }
        for (int c = 1; c <= cycles; c++) {
            System.out.print("Cycle " + c + " : [");
            Node current = head;
            do {
                System.out.print(current.data);
                current = current.next;
                if (current != head) {
                    System.out.print(" -> ");
                }
            } while (current != head);
            System.out.println("]");
        }
    }
}
