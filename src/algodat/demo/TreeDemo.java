package algodat.demo;

import algodat.tree.BinarySearchTree;
import algodat.tree.BinaryTree;
import algodat.tree.HeapTree;

public class TreeDemo {
    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("DEMO: TREE MODULE");
        System.out.println("========================================");

        // 1. BinaryTree (level-order insert)
        System.out.println("\n--- 1. BinaryTree (Level-Order Insert) ---");
        BinaryTree bt = new BinaryTree();
        for (int v : new int[]{1, 2, 3, 4, 5, 6, 7}) {
            bt.insert(v);
        }
        System.out.println("nodes=" + bt.countNodes() + ", height=" + bt.height()
                + ", isComplete=" + bt.isCompleteBinary()
                + ", isFull=" + bt.isFullBinary()
                + ", isStrict=" + bt.isStrictBinary());
        bt.preOrder();
        bt.inOrder();
        bt.postOrder();
        bt.levelOrder();

        // 2. BinarySearchTree
        System.out.println("\n--- 2. BinarySearchTree ---");
        BinarySearchTree bst = new BinarySearchTree();
        for (int v : new int[]{50, 30, 70, 20, 40, 60, 80}) {
            bst.insert(v);
        }
        bst.insert(40); // duplicate ignored
        System.out.println("nodes=" + bst.countNodes() + ", height=" + bst.height()
                + ", edgeHeight=" + bst.edgeHeight()
                + ", min=" + bst.findMin() + ", max=" + bst.findMax());
        System.out.println("search(60)=" + bst.search(60) + ", search(99)=" + bst.search(99));
        bst.preOrder();
        bst.inOrder();
        bst.postOrder();
        bst.levelOrder();

        System.out.println("Delete leaf (20) -> " + bst.delete(20));
        bst.inOrder();
        System.out.println("Delete 1-child (30) -> " + bst.delete(30));
        bst.inOrder();
        System.out.println("Delete 2-child root (50) -> " + bst.delete(50));
        bst.inOrder();
        bst.levelOrder();
        System.out.println("Delete missing (999) -> " + bst.delete(999));

        // 3. HeapTree (Min-Heap & Max-Heap + O(n) buildHeap)
        System.out.println("\n--- 3. HeapTree (Min-Heap) ---");
        HeapTree minHeap = new HeapTree(false, 4);
        minHeap.buildHeap(new int[]{40, 15, 30, 5, 20, 10, 25});
        System.out.println("peek=" + minHeap.peek() + ", size=" + minHeap.size());
        minHeap.preOrder();
        minHeap.inOrder();
        minHeap.postOrder();
        minHeap.levelOrder();
        minHeap.insert(2);
        System.out.print("Extract order (min): ");
        int prevMin = Integer.MIN_VALUE;
        while (!minHeap.isEmpty()) {
            int x = minHeap.extractRoot();
            System.out.print(x + " ");
            if (x < prevMin) {
                throw new AssertionError("Min-Heap violated ordering!");
            }
            prevMin = x;
        }
        System.out.println();

        System.out.println("\n--- 4. HeapTree (Max-Heap) ---");
        HeapTree maxHeap = new HeapTree(true, 4);
        for (int v : new int[]{12, 3, 27, 8, 19, 31}) {
            maxHeap.insert(v);
        }
        System.out.println("peek=" + maxHeap.peek() + ", size=" + maxHeap.size()
                + ", capacity=" + maxHeap.getCapacity());
        maxHeap.levelOrder();
        System.out.print("Extract order (max): ");
        int prevMax = Integer.MAX_VALUE;
        while (!maxHeap.isEmpty()) {
            int x = maxHeap.extractRoot();
            System.out.print(x + " ");
            if (x > prevMax) {
                throw new AssertionError("Max-Heap violated ordering!");
            }
            prevMax = x;
        }
        System.out.println();
    }
}
