package algodat.sorting;

import algodat.linkedlist.LinkedList;
import algodat.linkedlist.Node;

/**
 * Bubble Sort for {@link LinkedList} (node relinking) and primitive arrays.
 */
public class BubbleSort {

    private BubbleSort() {
    }

    /**
     * Sorts a {@link LinkedList} in ascending order using adjacent node swaps.
     * Safely preserves circular links if the list is circular.
     */
    public static void sort(LinkedList list) {
        if (list == null || list.getLength() <= 1) {
            return;
        }
        Node head = list.getHead();
        Node tail = list.getTail();
        boolean circular = (tail != null && tail.next == head);
        if (circular) {
            tail.next = null;
        }

        Node dummy = new Node(0, head);
        boolean swapped;
        Node end = null;
        do {
            swapped = false;
            Node prev = dummy;
            Node curr = dummy.next;
            while (curr != null && curr.next != end) {
                if (curr.data > curr.next.data) {
                    Node nextNode = curr.next;
                    curr.next = nextNode.next;
                    nextNode.next = curr;
                    prev.next = nextNode;
                    prev = nextNode;
                    swapped = true;
                } else {
                    prev = curr;
                    curr = curr.next;
                }
            }
            end = curr;
        } while (swapped);

        Node newHead = dummy.next;
        Node newTail = newHead;
        while (newTail.next != null) {
            newTail = newTail.next;
        }
        if (circular) {
            newTail.next = newHead;
        }
        list.setHead(newHead);
        list.setTail(newTail);
    }

    public static void sort(int[] arr) {
        if (arr == null || arr.length <= 1) {
            return;
        }
        int n = arr.length;
        boolean swapped = true;
        while (n > 1 && swapped) {
            swapped = false;
            for (int i = 0; i < n - 1; i++) {
                if (arr[i] > arr[i + 1]) {
                    int temp = arr[i];
                    arr[i] = arr[i + 1];
                    arr[i + 1] = temp;
                    swapped = true;
                }
            }
            n--;
        }
    }

    public static void sort(long[] arr) {
        if (arr == null || arr.length <= 1) {
            return;
        }
        int n = arr.length;
        boolean swapped = true;
        while (n > 1 && swapped) {
            swapped = false;
            for (int i = 0; i < n - 1; i++) {
                if (arr[i] > arr[i + 1]) {
                    long temp = arr[i];
                    arr[i] = arr[i + 1];
                    arr[i + 1] = temp;
                    swapped = true;
                }
            }
            n--;
        }
    }

    public static void sort(double[] arr) {
        if (arr == null || arr.length <= 1) {
            return;
        }
        int n = arr.length;
        boolean swapped = true;
        while (n > 1 && swapped) {
            swapped = false;
            for (int i = 0; i < n - 1; i++) {
                if (arr[i] > arr[i + 1]) {
                    double temp = arr[i];
                    arr[i] = arr[i + 1];
                    arr[i + 1] = temp;
                    swapped = true;
                }
            }
            n--;
        }
    }

    public static void sort(float[] arr) {
        if (arr == null || arr.length <= 1) {
            return;
        }
        int n = arr.length;
        boolean swapped = true;
        while (n > 1 && swapped) {
            swapped = false;
            for (int i = 0; i < n - 1; i++) {
                if (arr[i] > arr[i + 1]) {
                    float temp = arr[i];
                    arr[i] = arr[i + 1];
                    arr[i + 1] = temp;
                    swapped = true;
                }
            }
            n--;
        }
    }
}
