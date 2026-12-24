package algodat.stack;

/**
 * Stack (LIFO) abstract data type interface.
 */
public interface Stack {
    void push(int value);

    int pop();

    int peek();

    boolean isEmpty();

    int size();

    void clear();

    int search(int value);

    void printStack();
}
