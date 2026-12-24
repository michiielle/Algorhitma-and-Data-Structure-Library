package algodat.queue;

import java.util.Arrays;

/**
 * Min-Priority Queue backed by a dynamically resizing binary heap of {@link PriorityNode}.
 * Lower numeric priority values have higher urgency and are dequeued first.
 * {@code enqueue} and {@code dequeue} run in O(log n); {@code peek} runs in O(1).
 */
public class PriorityQueue {
    private static final int DEFAULT_CAPACITY = 16;

    private PriorityNode[] heap;
    private int size;

    public PriorityQueue() {
        this(DEFAULT_CAPACITY);
    }

    public PriorityQueue(int initialCapacity) {
        if (initialCapacity <= 0) {
            throw new IllegalArgumentException("Initial capacity must be greater than 0: " + initialCapacity);
        }
        this.heap = new PriorityNode[initialCapacity];
        this.size = 0;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public int size() {
        return size;
    }

    public void enqueue(int value, int priority) {
        enqueue(new PriorityNode(value, priority));
    }

    public void enqueue(PriorityNode node) {
        if (node == null) {
            throw new IllegalArgumentException("PriorityNode cannot be null.");
        }
        ensureCapacity();
        heap[size] = node;
        siftUp(size);
        size++;
    }

    public int peek() {
        return peekNode().getValue();
    }

    public int peekPriority() {
        return peekNode().getPriority();
    }

    public PriorityNode peekNode() {
        if (isEmpty()) {
            throw new IllegalStateException("PriorityQueue is empty: cannot peek.");
        }
        return heap[0];
    }

    public int dequeue() {
        return dequeueNode().getValue();
    }

    public PriorityNode dequeueNode() {
        if (isEmpty()) {
            throw new IllegalStateException("PriorityQueue underflow: cannot dequeue from an empty queue.");
        }
        PriorityNode min = heap[0];
        size--;
        heap[0] = heap[size];
        heap[size] = null;
        if (size > 0) {
            siftDown(0);
        }
        return min;
    }

    public void clear() {
        Arrays.fill(heap, 0, size, null);
        size = 0;
    }

    public void printQueue() {
        if (isEmpty()) {
            System.out.println("[] (size=0)");
            return;
        }
        System.out.print("[");
        for (int i = 0; i < size; i++) {
            System.out.print(heap[i]);
            if (i < size - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("] (size=" + size + ")");
    }

    private void ensureCapacity() {
        if (size == heap.length) {
            heap = Arrays.copyOf(heap, heap.length * 2);
        }
    }

    private void siftUp(int index) {
        while (index > 0) {
            int parent = (index - 1) / 2;
            if (heap[index].compareTo(heap[parent]) < 0) {
                swap(index, parent);
                index = parent;
            } else {
                break;
            }
        }
    }

    private void siftDown(int index) {
        while (true) {
            int smallest = index;
            int left = 2 * index + 1;
            int right = 2 * index + 2;
            if (left < size && heap[left].compareTo(heap[smallest]) < 0) {
                smallest = left;
            }
            if (right < size && heap[right].compareTo(heap[smallest]) < 0) {
                smallest = right;
            }
            if (smallest == index) {
                break;
            }
            swap(index, smallest);
            index = smallest;
        }
    }

    private void swap(int i, int j) {
        PriorityNode tmp = heap[i];
        heap[i] = heap[j];
        heap[j] = tmp;
    }
}
