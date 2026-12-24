package algodat.demo;

import algodat.linkedlist.CircularDoublyLinkedList;
import algodat.linkedlist.CircularSinglyLinkedList;
import algodat.linkedlist.DoublyLinkedList;
import algodat.linkedlist.DummyLinkedList;
import algodat.linkedlist.SinglyLinkedList;

public class LinkedListDemo {
    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("DEMO: LINKED LIST MODULE");
        System.out.println("========================================");

        // 1. SinglyLinkedList
        System.out.println("\n--- 1. SinglyLinkedList ---");
        SinglyLinkedList sll = new SinglyLinkedList();
        System.out.println("Empty? " + sll.isEmpty() + ", length=" + sll.getLength());
        try {
            sll.removeFirst();
            throw new AssertionError("Expected exception on empty removeFirst");
        } catch (IllegalStateException ex) {
            System.out.println("Empty removeFirst guard OK: " + ex.getMessage());
        }

        sll.addLast(10);
        sll.addLast(20);
        sll.addFirst(5);
        sll.insert(2, 15);
        sll.printList();

        sll.set(1, 12);
        System.out.println("get(1)=" + sll.get(1) + ", search(15)=" + sll.search(15));
        sll.swap(0, 3);
        sll.printList();
        System.out.println("retrieveHead=" + sll.retrieveHead());
        System.out.println("removeFirst=" + sll.removeFirst() + ", removeLast=" + sll.removeLast()
                + ", remove(1)=" + sll.remove(1));
        sll.printList();

        // 2. CircularSinglyLinkedList
        System.out.println("\n--- 2. CircularSinglyLinkedList ---");
        CircularSinglyLinkedList csll = new CircularSinglyLinkedList(new int[]{1, 2, 3});
        csll.addFirst(0);
        csll.insert(2, 99);
        csll.printList();
        System.out.println("isValidCircular=" + csll.isValidCircular());
        if (!csll.isValidCircular()) {
            throw new AssertionError("CSLL circular invariant broken!");
        }
        csll.printCycles(2);
        System.out.println("search(99)=" + csll.search(99) + ", get(2)=" + csll.get(2));
        csll.set(2, 50);
        csll.remove(2);
        csll.removeFirst();
        csll.removeLast();
        csll.printList();
        System.out.println("isValidCircular after removals=" + csll.isValidCircular());
        if (!csll.isValidCircular()) {
            throw new AssertionError("CSLL circular invariant broken after removals!");
        }

        // 3. DoublyLinkedList
        System.out.println("\n--- 3. DoublyLinkedList (O(n/2) bidirectional) ---");
        DoublyLinkedList dll = new DoublyLinkedList(new int[]{10, 20, 30, 40, 50});
        dll.addFirst(5);
        dll.insert(4, 35);
        dll.printList();
        dll.printReverse();
        System.out.println("get(1)=" + dll.get(1) + ", get(5)=" + dll.get(5));
        dll.set(5, 45);
        dll.remove(4);
        dll.printList();
        dll.printEvenIndices();
        dll.printEvenThenPrevious();

        // 4. CircularDoublyLinkedList
        System.out.println("\n--- 4. CircularDoublyLinkedList ---");
        CircularDoublyLinkedList cdll = new CircularDoublyLinkedList(new int[]{100, 200, 300});
        cdll.addFirst(50);
        cdll.insert(2, 150);
        cdll.printList();
        cdll.printReverse();
        cdll.printCycles(2);
        System.out.println("isValidCircular=" + cdll.isValidCircular());
        if (!cdll.isValidCircular()) {
            throw new AssertionError("CDLL circular invariant broken!");
        }
        cdll.removeFirst();
        cdll.removeLast();
        cdll.printList();
        System.out.println("isValidCircular after removals=" + cdll.isValidCircular());
        if (!cdll.isValidCircular()) {
            throw new AssertionError("CDLL circular invariant broken after removals!");
        }

        // 5. DummyLinkedList (preserved sentinel variant)
        System.out.println("\n--- 5. DummyLinkedList (Sentinel) ---");
        DummyLinkedList dummy = new DummyLinkedList();
        dummy.insertNext(1);
        dummy.insertNext(2);
        dummy.insertNext(3);
        dummy.printList();
        dummy.resetCurrent();
        System.out.println("deleteNext=" + dummy.deleteNext());
        dummy.printList();
    }
}
