package algodat.queue;

/**
 * Fixed-capacity circular array implementation of {@link Queue}.
 * Refactored from the original repository's {@code Queue} class.
 */
public class CircularArrayQueue implements Queue {
    private final int[] data;
    private int front;
    private int rear;
    private int size;
    private final int capacity;

    public CircularArrayQueue(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Capacity must be greater than 0: " + capacity);
        }
        this.capacity = capacity;
        this.data = new int[capacity];
        this.front = 0;
        this.rear = -1;
        this.size = 0;
    }

    public int getCapacity() {
        return capacity;
    }

    public boolean isFull() {
        return size == capacity;
    }

    @Override
    public boolean isEmpty() {
        return size == 0;
    }

    @Override
    public int size() {
        return size;
    }

    @Override
    public void enqueue(int value) {
        if (isFull()) {
            throw new IllegalStateException("Queue overflow: cannot enqueue " + value + " (capacity=" + capacity + ")");
        }
        rear = (rear + 1) % capacity;
        data[rear] = value;
        size++;
    }

    @Override
    public int dequeue() {
        if (isEmpty()) {
            throw new IllegalStateException("Queue underflow: cannot dequeue from an empty CircularArrayQueue.");
        }
        int removed = data[front];
        front = (front + 1) % capacity;
        size--;
        return removed;
    }

    @Override
    public int peek() {
        if (isEmpty()) {
            throw new IllegalStateException("Queue is empty: cannot peek.");
        }
        return data[front];
    }

    @Override
    public void clear() {
        front = 0;
        rear = -1;
        size = 0;
    }

    @Override
    public void printQueue() {
        if (isEmpty()) {
            System.out.println("[] (size=0)");
            return;
        }
        System.out.print("[");
        for (int i = 0; i < size; i++) {
            int idx = (front + i) % capacity;
            System.out.print(data[idx]);
            if (i < size - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("] (front=" + data[front] + ", rear=" + data[rear] + ", size=" + size + ")");
    }
}
