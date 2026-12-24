package algodat.stack;

/**
 * Fixed-capacity array-backed implementation of {@link Stack}.
 * Preserved and refactored from the original repository's {@code Stack} class.
 */
public class ArrayStack implements Stack {
    private final int[] data;
    private int top;
    private final int capacity;

    public ArrayStack(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Capacity must be greater than 0: " + capacity);
        }
        this.capacity = capacity;
        this.data = new int[capacity];
        this.top = -1;
    }

    public int getCapacity() {
        return capacity;
    }

    public boolean isFull() {
        return top == capacity - 1;
    }

    @Override
    public boolean isEmpty() {
        return top == -1;
    }

    @Override
    public int size() {
        return top + 1;
    }

    @Override
    public void push(int value) {
        if (isFull()) {
            throw new IllegalStateException("Stack overflow: cannot push " + value + " (capacity=" + capacity + ")");
        }
        data[++top] = value;
    }

    @Override
    public int pop() {
        if (isEmpty()) {
            throw new IllegalStateException("Stack underflow: cannot pop from an empty ArrayStack.");
        }
        return data[top--];
    }

    @Override
    public int peek() {
        if (isEmpty()) {
            throw new IllegalStateException("Stack is empty: cannot peek.");
        }
        return data[top];
    }

    @Override
    public void clear() {
        top = -1;
    }

    @Override
    public int search(int value) {
        int posFromTop = 0;
        for (int i = top; i >= 0; i--) {
            if (data[i] == value) {
                return posFromTop;
            }
            posFromTop++;
        }
        return -1;
    }

    @Override
    public void printStack() {
        if (isEmpty()) {
            System.out.println("[] (size=0)");
            return;
        }
        System.out.print("[");
        for (int i = 0; i <= top; i++) {
            System.out.print(data[i]);
            if (i < top) {
                System.out.print(", ");
            }
        }
        System.out.println("] (top=" + data[top] + ", size=" + size() + ")");
    }
}
