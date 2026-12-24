package algodat.sorting;

import algodat.linkedlist.LinkedList;
import algodat.linkedlist.Node;

/**
 * Quick Sort for {@link LinkedList} (3-way node partitioning) and primitive arrays.
 */
public class QuickSort {

    private QuickSort() {
    }

    private static final class HeadTail {
        final Node head;
        final Node tail;

        HeadTail(Node head, Node tail) {
            this.head = head;
            this.tail = tail;
        }
    }

    /**
     * Sorts a {@link LinkedList} in ascending order using 3-way node partitioning.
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

        HeadTail sorted = quickSortNodes(head);
        if (circular) {
            sorted.tail.next = sorted.head;
        }
        list.setHead(sorted.head);
        list.setTail(sorted.tail);
    }

    private static HeadTail quickSortNodes(Node head) {
        if (head == null || head.next == null) {
            return new HeadTail(head, head);
        }
        int pivot = head.data;
        Node lessDummy = new Node(0), lessTail = lessDummy;
        Node equalDummy = new Node(0), equalTail = equalDummy;
        Node greaterDummy = new Node(0), greaterTail = greaterDummy;

        Node curr = head;
        while (curr != null) {
            Node next = curr.next;
            curr.next = null;
            if (curr.data < pivot) {
                lessTail.next = curr;
                lessTail = curr;
            } else if (curr.data == pivot) {
                equalTail.next = curr;
                equalTail = curr;
            } else {
                greaterTail.next = curr;
                greaterTail = curr;
            }
            curr = next;
        }

        HeadTail left = quickSortNodes(lessDummy.next);
        HeadTail right = quickSortNodes(greaterDummy.next);

        Node newHead;
        Node newTail;
        if (left.head != null) {
            newHead = left.head;
            left.tail.next = equalDummy.next;
        } else {
            newHead = equalDummy.next;
        }

        if (right.head != null) {
            equalTail.next = right.head;
            newTail = right.tail;
        } else {
            newTail = equalTail;
        }
        return new HeadTail(newHead, newTail);
    }

    public static void sort(int[] arr) {
        if (arr == null || arr.length <= 1) {
            return;
        }
        sortInt(arr, 0, arr.length - 1);
    }

    private static void sortInt(int[] arr, int low, int high) {
        if (low < high) {
            int p = partitionInt(arr, low, high);
            sortInt(arr, low, p - 1);
            sortInt(arr, p + 1, high);
        }
    }

    private static int partitionInt(int[] arr, int low, int high) {
        int pivot = arr[high];
        int i = low - 1;
        for (int j = low; j < high; j++) {
            if (arr[j] < pivot) {
                i++;
                int tmp = arr[i];
                arr[i] = arr[j];
                arr[j] = tmp;
            }
        }
        int tmp = arr[i + 1];
        arr[i + 1] = arr[high];
        arr[high] = tmp;
        return i + 1;
    }

    public static void sort(long[] arr) {
        if (arr == null || arr.length <= 1) {
            return;
        }
        sortLong(arr, 0, arr.length - 1);
    }

    private static void sortLong(long[] arr, int low, int high) {
        if (low < high) {
            int p = partitionLong(arr, low, high);
            sortLong(arr, low, p - 1);
            sortLong(arr, p + 1, high);
        }
    }

    private static int partitionLong(long[] arr, int low, int high) {
        long pivot = arr[high];
        int i = low - 1;
        for (int j = low; j < high; j++) {
            if (arr[j] < pivot) {
                i++;
                long tmp = arr[i];
                arr[i] = arr[j];
                arr[j] = tmp;
            }
        }
        long tmp = arr[i + 1];
        arr[i + 1] = arr[high];
        arr[high] = tmp;
        return i + 1;
    }

    public static void sort(double[] arr) {
        if (arr == null || arr.length <= 1) {
            return;
        }
        sortDouble(arr, 0, arr.length - 1);
    }

    private static void sortDouble(double[] arr, int low, int high) {
        if (low < high) {
            int p = partitionDouble(arr, low, high);
            sortDouble(arr, low, p - 1);
            sortDouble(arr, p + 1, high);
        }
    }

    private static int partitionDouble(double[] arr, int low, int high) {
        double pivot = arr[high];
        int i = low - 1;
        for (int j = low; j < high; j++) {
            if (arr[j] < pivot) {
                i++;
                double tmp = arr[i];
                arr[i] = arr[j];
                arr[j] = tmp;
            }
        }
        double tmp = arr[i + 1];
        arr[i + 1] = arr[high];
        arr[high] = tmp;
        return i + 1;
    }

    public static void sort(float[] arr) {
        if (arr == null || arr.length <= 1) {
            return;
        }
        sortFloat(arr, 0, arr.length - 1);
    }

    private static void sortFloat(float[] arr, int low, int high) {
        if (low < high) {
            int p = partitionFloat(arr, low, high);
            sortFloat(arr, low, p - 1);
            sortFloat(arr, p + 1, high);
        }
    }

    private static int partitionFloat(float[] arr, int low, int high) {
        float pivot = arr[high];
        int i = low - 1;
        for (int j = low; j < high; j++) {
            if (arr[j] < pivot) {
                i++;
                float tmp = arr[i];
                arr[i] = arr[j];
                arr[j] = tmp;
            }
        }
        float tmp = arr[i + 1];
        arr[i + 1] = arr[high];
        arr[high] = tmp;
        return i + 1;
    }
}
