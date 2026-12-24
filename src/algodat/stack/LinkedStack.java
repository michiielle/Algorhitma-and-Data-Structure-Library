package algodat.stack;

import algodat.linkedlist.Node;
import algodat.linkedlist.SinglyLinkedList;

/**
 * Unbounded {@link Stack} implementation composing {@link SinglyLinkedList}.
 * All core stack operations ({@code push}, {@code pop}, {@code peek}) run in O(1) time.
 */
public class LinkedStack implements Stack {
    private final SinglyLinkedList list;

    public LinkedStack() {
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
    public void push(int value) {
        list.addFirst(value);
    }

    @Override
    public int pop() {
        if (isEmpty()) {
            throw new IllegalStateException("Stack underflow: cannot pop from an empty LinkedStack.");
        }
        return list.removeFirst();
    }

    @Override
    public int peek() {
        if (isEmpty()) {
            throw new IllegalStateException("Stack is empty: cannot peek.");
        }
        return list.retrieveHead();
    }

    @Override
    public void clear() {
        list.clear();
    }

    @Override
    public int search(int value) {
        return list.search(value);
    }

    @Override
    public void printStack() {
        if (isEmpty()) {
            System.out.println("[] (size=0)");
            return;
        }
        System.out.print("(top) [");
        Node current = list.getHead();
        while (current != null) {
            System.out.print(current.data);
            if (current.next != null) {
                System.out.print(" -> ");
            }
            current = current.next;
        }
        System.out.println("] (size=" + size() + ")");
    }
}
