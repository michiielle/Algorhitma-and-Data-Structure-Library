package algodat.sorting;

import algodat.linkedlist.LinkedList;
import algodat.linkedlist.Node;

/**
 * Selection Sort for {@link LinkedList} (node relinking) and primitive arrays.
 */
public class SelectionSort {

    private SelectionSort() {
    }

    /**
     * Sorts a {@link LinkedList} in ascending order by extracting minimum nodes sequentially.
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

        Node unsorted = head;
        Node sortedDummy = new Node(0);
        Node sortedTail = sortedDummy;

        while (unsorted != null) {
            Node minPrev = null;
            Node minNode = unsorted;
            Node prev = unsorted;
            Node curr = unsorted.next;
            while (curr != null) {
                if (curr.data < minNode.data) {
                    minPrev = prev;
                    minNode = curr;
                }
                prev = curr;
                curr = curr.next;
            }
            if (minPrev == null) {
                unsorted = minNode.next;
            } else {
                minPrev.next = minNode.next;
            }
            minNode.next = null;
            sortedTail.next = minNode;
            sortedTail = minNode;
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
        for (int i = 0; i < arr.length - 1; i++) {
            int minIdx = i;
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[j] < arr[minIdx]) {
                    minIdx = j;
                }
            }
            if (minIdx != i) {
                int tmp = arr[i];
                arr[i] = arr[minIdx];
                arr[minIdx] = tmp;
            }
        }
    }

    public static void sort(long[] arr) {
        if (arr == null || arr.length <= 1) {
            return;
        }
        for (int i = 0; i < arr.length - 1; i++) {
            int minIdx = i;
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[j] < arr[minIdx]) {
                    minIdx = j;
                }
            }
            if (minIdx != i) {
                long tmp = arr[i];
                arr[i] = arr[minIdx];
                arr[minIdx] = tmp;
            }
        }
    }

    public static void sort(double[] arr) {
        if (arr == null || arr.length <= 1) {
            return;
        }
        for (int i = 0; i < arr.length - 1; i++) {
            int minIdx = i;
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[j] < arr[minIdx]) {
                    minIdx = j;
                }
            }
            if (minIdx != i) {
                double tmp = arr[i];
                arr[i] = arr[minIdx];
                arr[minIdx] = tmp;
            }
        }
    }

    public static void sort(float[] arr) {
        if (arr == null || arr.length <= 1) {
            return;
        }
        for (int i = 0; i < arr.length - 1; i++) {
            int minIdx = i;
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[j] < arr[minIdx]) {
                    minIdx = j;
                }
            }
            if (minIdx != i) {
                float tmp = arr[i];
                arr[i] = arr[minIdx];
                arr[minIdx] = tmp;
            }
        }
    }
}
