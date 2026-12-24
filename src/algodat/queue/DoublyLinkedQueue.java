package algodat.queue;

import algodat.linkedlist.DoubleNode;
import algodat.linkedlist.DoublyLinkedList;

/**
 * Unbounded FIFO {@link Queue} composing {@link DoublyLinkedList}.
 * All core queue operations run in O(1) time; also supports deque helpers
 * ({@link #enqueueFront(int)}, {@link #dequeueRear()}, {@link #peekRear()}).
 */
public class DoublyLinkedQueue implements Queue {
    private final DoublyLinkedList list;

    public DoublyLinkedQueue() {
        this.list = new DoublyLinkedList();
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

    public void enqueueFront(int value) {
        list.addFirst(value);
    }

    @Override
    public int dequeue() {
        if (isEmpty()) {
            throw new IllegalStateException("Queue underflow: cannot dequeue from an empty DoublyLinkedQueue.");
        }
        return list.removeFirst();
    }

    public int dequeueRear() {
        if (isEmpty()) {
            throw new IllegalStateException("Queue underflow: cannot dequeueRear from an empty DoublyLinkedQueue.");
        }
        return list.removeLast();
    }

    @Override
    public int peek() {
        if (isEmpty()) {
            throw new IllegalStateException("Queue is empty: cannot peek.");
        }
        return list.getHead().data;
    }

    public int peekRear() {
        if (isEmpty()) {
            throw new IllegalStateException("Queue is empty: cannot peekRear.");
        }
        return list.getTail().data;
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
        DoubleNode current = list.getHead();
        while (current != null) {
            System.out.print(current.data);
            if (current.next != null) {
                System.out.print(" <-> ");
            }
            current = current.next;
        }
        System.out.println("] (rear, size=" + size() + ")");
    }
}
