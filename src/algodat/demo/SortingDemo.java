package algodat.demo;

import algodat.linkedlist.CircularSinglyLinkedList;
import algodat.linkedlist.LinkedList;
import algodat.linkedlist.Node;
import algodat.linkedlist.SinglyLinkedList;
import algodat.sorting.BubbleSort;
import algodat.sorting.HeapSort;
import algodat.sorting.InsertionSort;
import algodat.sorting.MergeSort;
import algodat.sorting.QuickSort;
import algodat.sorting.SelectionSort;
import algodat.sorting.ShellSort;
import java.util.Arrays;

public class SortingDemo {

    private static boolean isSortedList(LinkedList list) {
        if (list.isEmpty()) {
            return true;
        }
        Node head = list.getHead();
        Node tail = list.getTail();
        boolean circular = (tail != null && tail.next == head);
        if (circular && list instanceof CircularSinglyLinkedList csll && !csll.isValidCircular()) {
            return false;
        }
        Node curr = head;
        int count = 0;
        while (count < list.getLength() - 1) {
            if (curr.data > curr.next.data) {
                return false;
            }
            curr = curr.next;
            count++;
        }
        return curr == tail;
    }

    private static boolean isSortedArray(int[] arr) {
        for (int i = 1; i < arr.length; i++) {
            if (arr[i - 1] > arr[i]) {
                return false;
            }
        }
        return true;
    }

    private static String listToString(LinkedList list) {
        StringBuilder sb = new StringBuilder("[");
        Node curr = list.getHead();
        for (int i = 0; i < list.getLength(); i++) {
            sb.append(curr.data);
            if (i < list.getLength() - 1) {
                sb.append(", ");
            }
            curr = curr.next;
        }
        return sb.append("]").toString();
    }

    private static void verifyListSuite(String label, int[] data) {
        System.out.println(label + " : " + Arrays.toString(data));
        String[] names = {"Bubble", "Selection", "Insertion", "Merge", "Quick"};
        for (String name : names) {
            SinglyLinkedList list = new SinglyLinkedList(data);
            switch (name) {
                case "Bubble" -> BubbleSort.sort(list);
                case "Selection" -> SelectionSort.sort(list);
                case "Insertion" -> InsertionSort.sort(list);
                case "Merge" -> MergeSort.sort(list);
                case "Quick" -> QuickSort.sort(list);
            }
            boolean ok = isSortedList(list);
            System.out.printf("  %-10s: %s (%s)%n", name, listToString(list), ok ? "OK" : "FAIL");
            if (!ok) {
                throw new AssertionError(name + " sort failed on " + label);
            }
        }
    }

    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("DEMO: SORTING MODULE");
        System.out.println("========================================");

        System.out.println("\n--- 1. LinkedList Sorts (SinglyLinkedList) ---");
        verifyListSuite("Random    ", new int[]{14, 3, 28, 7, 14, 19, 1});
        verifyListSuite("Descending", new int[]{9, 7, 5, 3, 1});
        verifyListSuite("Ascending ", new int[]{2, 4, 6, 8, 10});
        verifyListSuite("Signed    ", new int[]{-8, 12, -15, 0, -8, 4});
        verifyListSuite("AllSame   ", new int[]{6, 6, 6, 6});
        verifyListSuite("Single    ", new int[]{42});
        verifyListSuite("Empty     ", new int[]{});

        System.out.println("\n--- 2. CircularSinglyLinkedList Sort Check ---");
        int[] base = {25, 10, 35, 5, 20, 10};
        for (String name : new String[]{"Bubble", "Selection", "Insertion", "Merge", "Quick"}) {
            CircularSinglyLinkedList clist = new CircularSinglyLinkedList(base);
            switch (name) {
                case "Bubble" -> BubbleSort.sort(clist);
                case "Selection" -> SelectionSort.sort(clist);
                case "Insertion" -> InsertionSort.sort(clist);
                case "Merge" -> MergeSort.sort(clist);
                case "Quick" -> QuickSort.sort(clist);
            }
            boolean ok = isSortedList(clist) && clist.isValidCircular();
            System.out.printf("  %-10s: %s (circular=%b, %s)%n",
                    name, listToString(clist), clist.isValidCircular(), ok ? "OK" : "FAIL");
            if (!ok) {
                throw new AssertionError(name + " sort failed circular invariant!");
            }
        }

        System.out.println("\n--- 3. Bonus Primitive Array Sorts (Shell & Heap) ---");
        int[] a1 = {14, 3, 28, 7, 14, 19, 1};
        int[] a2 = Arrays.copyOf(a1, a1.length);
        ShellSort.sort(a1);
        HeapSort.sort(a2);
        System.out.println("  ShellSort : " + Arrays.toString(a1) + " (" + (isSortedArray(a1) ? "OK" : "FAIL") + ")");
        System.out.println("  HeapSort  : " + Arrays.toString(a2) + " (" + (isSortedArray(a2) ? "OK" : "FAIL") + ")");
        if (!isSortedArray(a1) || !isSortedArray(a2)) {
            throw new AssertionError("Array bonus sort failed!");
        }
    }
}
