package algodat.queue;

import algodat.linkedlist.Node;
import algodat.linkedlist.SinglyLinkedList;

/**
 * Unbounded FIFO {@link Queue} composing {@link SinglyLinkedList}.
 * {@code enqueue}, {@code dequeue}, and {@code peek} all execute in O(1) time.
 */
public class LinkedQueue implements Queue {
    private final SinglyLinkedList list;

    public LinkedQueue() {
        this.list = new SinglyLinkedList();
    }

    @Override
    public boolean isEmpty() {
        return list.isEmpty();
    }

    @Override
    public int size() {
        return list.getLength();
    }

    @Override
    public void enqueue(int value) {
        list.addLast(value);
    }

    @Override
    public int dequeue() {
        if (isEmpty()) {
            throw new IllegalStateException("Queue underflow: cannot dequeue from an empty LinkedQueue.");
        }
        return list.removeFirst();
    }

    @Override
    public int peek() {
        if (isEmpty()) {
            throw new IllegalStateException("Queue is empty: cannot peek.");
        }
        return list.retrieveHead();
    }

    @Override
    public void clear() {
        list.clear();
    }

    @Override
    public void printQueue() {
        if (isEmpty()) {
            System.out.println("[] (size=0)");
            return;
        }
        System.out.print("(front) [");
        Node current = list.getHead();
        while (current != null) {
            System.out.print(current.data);
            if (current.next != null) {
                System.out.print(" -> ");
            }
            current = current.next;
        }
        System.out.println("] (rear, size=" + size() + ")");
    }
}
