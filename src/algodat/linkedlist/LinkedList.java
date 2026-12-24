package algodat.linkedlist;

/**
 * Abstract base ADT for node-based singly linked lists (linear and circular).
 * Exposes {@code head}, {@code tail}, and {@code length} accessors so external
 * packages (such as {@code algodat.sorting}) can rearrange nodes cleanly.
 */
public abstract class LinkedList {
    protected Node head;
    protected Node tail;
    protected int length;

    protected LinkedList() {
        this.head = null;
        this.tail = null;
        this.length = 0;
    }

    public Node getHead() {
        return head;
    }

    public void setHead(Node head) {
        this.head = head;
    }

    public Node getTail() {
        return tail;
    }

    public void setTail(Node tail) {
        this.tail = tail;
    }

    public int getLength() {
        return length;
    }

    public boolean isEmpty() {
        return length == 0 || head == null;
    }

    /**
     * Returns the value stored at {@code head}, or throws if the list is empty.
     */
    public int retrieveHead() {
        if (isEmpty()) {
            throw new IllegalStateException("List is empty.");
        }
        return head.data;
    }

    public abstract void addFirst(int value);

    public abstract void addLast(int value);

    public abstract void insert(int index, int value);

    public abstract int get(int index);

    public abstract void set(int index, int value);

    public abstract int removeFirst();

    public abstract int removeLast();

    public abstract int remove(int index);

    public abstract int search(int value);

    public abstract void swap(int index1, int index2);

    public abstract void clear();

    public abstract void printList();
}
