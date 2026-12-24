package algodat.sorting;

import algodat.linkedlist.LinkedList;
import algodat.linkedlist.Node;

/**
 * Merge Sort for {@link LinkedList} (top-down split &amp; merge) and primitive arrays.
 */
public class MergeSort {

    private MergeSort() {
    }

    /**
     * Sorts a {@link LinkedList} in ascending order in O(n log n) time (stable).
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

        Node newHead = mergeSortNodes(head);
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

    private static Node mergeSortNodes(Node head) {
        if (head == null || head.next == null) {
            return head;
        }
        Node slow = head;
        Node fast = head.next;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        Node rightHead = slow.next;
        slow.next = null;

        Node left = mergeSortNodes(head);
        Node right = mergeSortNodes(rightHead);
        return mergeNodes(left, right);
    }

    private static Node mergeNodes(Node a, Node b) {
        Node dummy = new Node(0);
        Node tail = dummy;
        while (a != null && b != null) {
            if (a.data <= b.data) {
                tail.next = a;
                a = a.next;
            } else {
                tail.next = b;
                b = b.next;
            }
            tail = tail.next;
        }
        tail.next = (a != null) ? a : b;
        return dummy.next;
    }

    public static void sort(int[] arr) {
        if (arr == null || arr.length <= 1) {
            return;
        }
        sortInt(arr, 0, arr.length - 1);
    }

    private static void sortInt(int[] arr, int l, int r) {
        if (l >= r) {
            return;
        }
        int m = l + (r - l) / 2;
        sortInt(arr, l, m);
        sortInt(arr, m + 1, r);
        mergeInt(arr, l, m, r);
    }

    private static void mergeInt(int[] arr, int l, int m, int r) {
        int n1 = m - l + 1;
        int n2 = r - m;
        int[] left = new int[n1];
        int[] right = new int[n2];
        System.arraycopy(arr, l, left, 0, n1);
        System.arraycopy(arr, m + 1, right, 0, n2);
        int i = 0, j = 0, k = l;
        while (i < n1 && j < n2) {
            arr[k++] = (left[i] <= right[j]) ? left[i++] : right[j++];
        }
        while (i < n1) {
            arr[k++] = left[i++];
        }
        while (j < n2) {
            arr[k++] = right[j++];
        }
    }

    public static void sort(long[] arr) {
        if (arr == null || arr.length <= 1) {
            return;
        }
        sortLong(arr, 0, arr.length - 1);
    }

    private static void sortLong(long[] arr, int l, int r) {
        if (l >= r) {
            return;
        }
        int m = l + (r - l) / 2;
        sortLong(arr, l, m);
        sortLong(arr, m + 1, r);
        mergeLong(arr, l, m, r);
    }

    private static void mergeLong(long[] arr, int l, int m, int r) {
        int n1 = m - l + 1;
        int n2 = r - m;
        long[] left = new long[n1];
        long[] right = new long[n2];
        System.arraycopy(arr, l, left, 0, n1);
        System.arraycopy(arr, m + 1, right, 0, n2);
        int i = 0, j = 0, k = l;
        while (i < n1 && j < n2) {
            arr[k++] = (left[i] <= right[j]) ? left[i++] : right[j++];
        }
        while (i < n1) {
            arr[k++] = left[i++];
        }
        while (j < n2) {
            arr[k++] = right[j++];
        }
    }

    public static void sort(double[] arr) {
        if (arr == null || arr.length <= 1) {
            return;
        }
        sortDouble(arr, 0, arr.length - 1);
    }

    private static void sortDouble(double[] arr, int l, int r) {
        if (l >= r) {
            return;
        }
        int m = l + (r - l) / 2;
        sortDouble(arr, l, m);
        sortDouble(arr, m + 1, r);
        mergeDouble(arr, l, m, r);
    }

    private static void mergeDouble(double[] arr, int l, int m, int r) {
        int n1 = m - l + 1;
        int n2 = r - m;
        double[] left = new double[n1];
        double[] right = new double[n2];
        System.arraycopy(arr, l, left, 0, n1);
        System.arraycopy(arr, m + 1, right, 0, n2);
        int i = 0, j = 0, k = l;
        while (i < n1 && j < n2) {
            arr[k++] = (left[i] <= right[j]) ? left[i++] : right[j++];
        }
        while (i < n1) {
            arr[k++] = left[i++];
        }
        while (j < n2) {
            arr[k++] = right[j++];
        }
    }

    public static void sort(float[] arr) {
        if (arr == null || arr.length <= 1) {
            return;
        }
        sortFloat(arr, 0, arr.length - 1);
    }

    private static void sortFloat(float[] arr, int l, int r) {
        if (l >= r) {
            return;
        }
        int m = l + (r - l) / 2;
        sortFloat(arr, l, m);
        sortFloat(arr, m + 1, r);
        mergeFloat(arr, l, m, r);
    }

    private static void mergeFloat(float[] arr, int l, int m, int r) {
        int n1 = m - l + 1;
        int n2 = r - m;
        float[] left = new float[n1];
        float[] right = new float[n2];
        System.arraycopy(arr, l, left, 0, n1);
        System.arraycopy(arr, m + 1, right, 0, n2);
        int i = 0, j = 0, k = l;
        while (i < n1 && j < n2) {
            arr[k++] = (left[i] <= right[j]) ? left[i++] : right[j++];
        }
        while (i < n1) {
            arr[k++] = left[i++];
        }
        while (j < n2) {
            arr[k++] = right[j++];
        }
    }
}
