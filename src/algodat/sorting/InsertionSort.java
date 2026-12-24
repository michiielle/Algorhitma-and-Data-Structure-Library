package algodat.sorting;

import algodat.linkedlist.LinkedList;
import algodat.linkedlist.Node;

/**
 * Insertion Sort for {@link LinkedList} (node relinking) and primitive arrays.
 */
public class InsertionSort {

    private InsertionSort() {
    }

    /**
     * Sorts a {@link LinkedList} in ascending order by inserting nodes into a sorted chain.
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

        Node sortedDummy = new Node(0);
        Node sortedTail = null;
        Node curr = head;
        while (curr != null) {
            Node next = curr.next;
            Node prev = sortedDummy;
            while (prev.next != null && prev.next.data <= curr.data) {
                prev = prev.next;
            }
            curr.next = prev.next;
            prev.next = curr;
            if (curr.next == null) {
                sortedTail = curr;
            }
            curr = next;
        }

        Node newHead = sortedDummy.next;
        if (circular) {
            sortedTail.next = newHead;
        }
        list.setHead(newHead);
        list.setTail(sortedTail);
    }

    public static void sort(int[] arr) {
        if (arr == null || arr.length <= 1) {
            return;
        }
        for (int i = 1; i < arr.length; i++) {
            int key = arr[i];
            int j = i - 1;
            while (j >= 0 && arr[j] > key) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = key;
        }
    }

    public static void sort(long[] arr) {
        if (arr == null || arr.length <= 1) {
            return;
        }
        for (int i = 1; i < arr.length; i++) {
            long key = arr[i];
            int j = i - 1;
            while (j >= 0 && arr[j] > key) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = key;
        }
    }

    public static void sort(double[] arr) {
        if (arr == null || arr.length <= 1) {
            return;
        }
        for (int i = 1; i < arr.length; i++) {
            double key = arr[i];
            int j = i - 1;
            while (j >= 0 && arr[j] > key) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = key;
        }
    }

    public static void sort(float[] arr) {
        if (arr == null || arr.length <= 1) {
            return;
        }
        for (int i = 1; i < arr.length; i++) {
            float key = arr[i];
            int j = i - 1;
            while (j >= 0 && arr[j] > key) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = key;
        }
    }
}
