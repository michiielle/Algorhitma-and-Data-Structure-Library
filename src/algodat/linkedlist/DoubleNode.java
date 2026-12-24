package algodat.linkedlist;

/**
 * Doubly linked node holding an integer payload and references to both previous and next nodes.
 */
public class DoubleNode {
    public int data;
    public DoubleNode next;
    public DoubleNode prev;

    public DoubleNode(int data) {
        this.data = data;
        this.next = null;
        this.prev = null;
    }

    public DoubleNode(int data, DoubleNode prev, DoubleNode next) {
        this.data = data;
        this.prev = prev;
        this.next = next;
    }

    public int getData() {
        return data;
    }

    public void setData(int data) {
        this.data = data;
    }

    public DoubleNode getNext() {
        return next;
    }

    public void setNext(DoubleNode next) {
        this.next = next;
    }

    public DoubleNode getPrev() {
        return prev;
    }

    public void setPrev(DoubleNode prev) {
        this.prev = prev;
    }

    @Override
    public String toString() {
        return String.valueOf(data);
    }
}
