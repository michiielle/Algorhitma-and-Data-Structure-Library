package algodat.queue;

/**
 * Queue (FIFO) abstract data type interface.
 */
public interface Queue {
    void enqueue(int value);

    int dequeue();

    int peek();

    boolean isEmpty();

    int size();

    void clear();

    void printQueue();
}
