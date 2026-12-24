package algodat.tree;

import java.util.Arrays;

/**
 * Array-backed Binary Heap supporting both Min-Heap and Max-Heap modes.
 * Automatically resizes its backing {@code int[]} array, supports O(n)
 * {@link #buildHeap(int[])}, and provides all 4 tree traversals.
 */
public class HeapTree {
    private static final int DEFAULT_CAPACITY = 16;

    private final boolean isMaxHeap;
    private int[] data;
    private int size;

    public HeapTree(boolean isMaxHeap) {
        this(isMaxHeap, DEFAULT_CAPACITY);
    }

    public HeapTree(boolean isMaxHeap, int initialCapacity) {
        if (initialCapacity <= 0) {
            throw new IllegalArgumentException("Initial capacity must be greater than 0: " + initialCapacity);
        }
        this.isMaxHeap = isMaxHeap;
        this.data = new int[initialCapacity];
        this.size = 0;
    }

    public boolean isMaxHeap() {
        return isMaxHeap;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public int size() {
        return size;
    }

    public int getCapacity() {
        return data.length;
    }

    public void clear() {
        size = 0;
    }

    public void insert(int value) {
        if (size == data.length) {
            data = Arrays.copyOf(data, data.length * 2);
        }
        data[size] = value;
        siftUp(size);
        size++;
    }

    public int peek() {
        if (isEmpty()) {
            throw new IllegalStateException("HeapTree is empty: cannot peek.");
        }
        return data[0];
    }

    public int extractRoot() {
        if (isEmpty()) {
            throw new IllegalStateException("HeapTree underflow: cannot extractRoot from an empty heap.");
        }
        int rootVal = data[0];
        size--;
        data[0] = data[size];
        if (size > 0) {
            siftDown(0);
        }
        return rootVal;
    }

    /**
     * Replaces the heap contents with {@code values} using Floyd's O(n) bottom-up heapify.
     */
    public void buildHeap(int[] values) {
        if (values == null || values.length == 0) {
            clear();
            return;
        }
        int requiredCap = Math.max(DEFAULT_CAPACITY, values.length);
        data = Arrays.copyOf(values, requiredCap);
        size = values.length;
        for (int i = size / 2 - 1; i >= 0; i--) {
            siftDown(i);
        }
    }

    private boolean hasHigherPriority(int a, int b) {
        return isMaxHeap ? (a > b) : (a < b);
    }

    private void siftUp(int index) {
        while (index > 0) {
            int parent = (index - 1) / 2;
            if (hasHigherPriority(data[index], data[parent])) {
                swap(index, parent);
                index = parent;
            } else {
                break;
            }
        }
    }

    private void siftDown(int index) {
        while (true) {
            int best = index;
            int left = 2 * index + 1;
            int right = 2 * index + 2;
            if (left < size && hasHigherPriority(data[left], data[best])) {
                best = left;
            }
            if (right < size && hasHigherPriority(data[right], data[best])) {
                best = right;
            }
            if (best == index) {
                break;
            }
            swap(index, best);
            index = best;
        }
    }

    private void swap(int i, int j) {
        int tmp = data[i];
        data[i] = data[j];
        data[j] = tmp;
    }

    public void preOrder() {
        System.out.print("Pre-Order   : ");
        if (isEmpty()) {
            System.out.println("(empty)");
            return;
        }
        preOrderRecursive(0);
        System.out.println();
    }

    private void preOrderRecursive(int index) {
        if (index >= size) {
            return;
        }
        System.out.print(data[index] + " ");
        preOrderRecursive(2 * index + 1);
        preOrderRecursive(2 * index + 2);
    }

    public void inOrder() {
        System.out.print("In-Order    : ");
        if (isEmpty()) {
            System.out.println("(empty)");
            return;
        }
        inOrderRecursive(0);
        System.out.println();
    }

    private void inOrderRecursive(int index) {
        if (index >= size) {
            return;
        }
        inOrderRecursive(2 * index + 1);
        System.out.print(data[index] + " ");
        inOrderRecursive(2 * index + 2);
    }

    public void postOrder() {
        System.out.print("Post-Order  : ");
        if (isEmpty()) {
            System.out.println("(empty)");
            return;
        }
        postOrderRecursive(0);
        System.out.println();
    }

    private void postOrderRecursive(int index) {
        if (index >= size) {
            return;
        }
        postOrderRecursive(2 * index + 1);
        postOrderRecursive(2 * index + 2);
        System.out.print(data[index] + " ");
    }

    public void levelOrder() {
        System.out.print("Level-Order : ");
        if (isEmpty()) {
            System.out.println("(empty)");
            return;
        }
        for (int i = 0; i < size; i++) {
            System.out.print(data[i] + " ");
        }
        System.out.println();
    }
}
