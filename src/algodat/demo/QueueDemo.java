package algodat.demo;

import algodat.queue.CircularArrayQueue;
import algodat.queue.DoublyLinkedQueue;
import algodat.queue.LinkedQueue;
import algodat.queue.PalindromeChecker;
import algodat.queue.PriorityNode;
import algodat.queue.PriorityQueue;
import algodat.queue.Queue;

public class QueueDemo {
    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("DEMO: QUEUE MODULE");
        System.out.println("========================================");

        System.out.println("\n--- 1. CircularArrayQueue (implements Queue) ---");
        CircularArrayQueue caq = new CircularArrayQueue(5);
        caq.enqueue(10);
        caq.enqueue(20);
        caq.enqueue(30);
        System.out.println("peek=" + caq.peek() + ", dequeue=" + caq.dequeue());
        caq.enqueue(40);
        caq.enqueue(50);
        caq.enqueue(60);
        caq.printQueue();
        System.out.println("isFull=" + caq.isFull());
        try {
            caq.enqueue(70);
            throw new AssertionError("Expected queue overflow!");
        } catch (IllegalStateException ex) {
            System.out.println("Overflow guard OK: " + ex.getMessage());
        }
        caq.clear();
        System.out.println("After clear -> isEmpty=" + caq.isEmpty());

        System.out.println("\n--- 2. LinkedQueue (via SinglyLinkedList) ---");
        Queue lq = new LinkedQueue();
        lq.enqueue(1);
        lq.enqueue(2);
        lq.enqueue(3);
        lq.printQueue();
        System.out.println("dequeue=" + lq.dequeue());
        lq.printQueue();

        System.out.println("\n--- 3. DoublyLinkedQueue (via DoublyLinkedList) ---");
        DoublyLinkedQueue dlq = new DoublyLinkedQueue();
        dlq.enqueue(100);
        dlq.enqueue(200);
        dlq.enqueueFront(50);
        dlq.printQueue();
        System.out.println("dequeue=" + dlq.dequeue() + ", dequeueRear=" + dlq.dequeueRear());
        dlq.printQueue();

        System.out.println("\n--- 4. PriorityQueue (Min-Heap of PriorityNode) ---");
        PriorityQueue pq = new PriorityQueue(2);
        pq.enqueue(100, 3);
        pq.enqueue(200, 1);
        pq.enqueue(300, 2);
        pq.enqueue(new PriorityNode(400, 0));
        pq.printQueue();
        int prev = Integer.MIN_VALUE;
        System.out.print("Drain order: ");
        while (!pq.isEmpty()) {
            PriorityNode node = pq.dequeueNode();
            System.out.print(node + " ");
            if (node.getPriority() < prev) {
                throw new AssertionError("PriorityQueue out of order!");
            }
            prev = node.getPriority();
        }
        System.out.println();

        System.out.println("\n--- 5. PalindromeChecker ---");
        String[] tests = {"katak", "kasur rusak", "Race Car", "algodat"};
        boolean[] expected = {true, true, true, false};
        for (int i = 0; i < tests.length; i++) {
            boolean result = PalindromeChecker.isPalindrome(tests[i]);
            System.out.printf("  %-14s -> %b%n", tests[i], result);
            if (result != expected[i]) {
                throw new AssertionError("Palindrome mismatch for: " + tests[i]);
            }
        }
    }
}
