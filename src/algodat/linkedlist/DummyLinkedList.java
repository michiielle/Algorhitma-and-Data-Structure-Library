package algodat.linkedlist;

/**
 * Sentinel (dummy-head) singly linked list with a cursor reference.
 * Preserved from the original repository's {@code LinkedList.DummyLinkedList}.
 */
public class DummyLinkedList {
    private final Node dummyHead;
    private Node current;
    private int length;

    public DummyLinkedList() {
        this.dummyHead = new Node(-1, null);
        this.current = this.dummyHead;
        this.length = 0;
    }

    public int getLength() {
        return length;
    }

    public boolean isEmpty() {
        return length == 0;
    }

    public void resetCurrent() {
        current = dummyHead;
    }

    public void insertNext(int value) {
        Node node = new Node(value, current.next);
        current.next = node;
        current = node;
        length++;
    }

    public int deleteNext() {
        if (current.next == null) {
            throw new IllegalStateException("No node after cursor to delete.");
        }
        Node target = current.next;
        current.next = target.next;
        length--;
        return target.data;
    }

    public void printList() {
        Node runner = dummyHead.next;
        System.out.print("(dummy) -> [");
        while (runner != null) {
            System.out.print(runner.data);
            if (runner.next != null) {
                System.out.print(" -> ");
            }
            runner = runner.next;
        }
        System.out.println("] (length=" + length + ")");
    }
}
