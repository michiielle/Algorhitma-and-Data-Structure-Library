package algodat.tree;

import java.util.LinkedList;
import java.util.Queue;

/**
 * General binary tree supporting level-order insertion, structural checks
 * (strict, full, complete), and all 4 traversals (pre/in/post/level-order).
 */
public class BinaryTree {
    protected TreeNode root;

    public BinaryTree() {
        this.root = null;
    }

    public boolean isEmpty() {
        return root == null;
    }

    public TreeNode getRoot() {
        return root;
    }

    public void clear() {
        root = null;
    }

    /**
     * Inserts {@code value} into the first available position in level-order (left to right),
     * keeping the tree complete.
     */
    public void insert(int value) {
        TreeNode newNode = new TreeNode(value);
        if (root == null) {
            root = newNode;
            return;
        }
        Queue<TreeNode> queue = new LinkedList<>();
        queue.add(root);
        while (!queue.isEmpty()) {
            TreeNode current = queue.poll();
            if (current.left == null) {
                current.left = newNode;
                return;
            }
            if (current.right == null) {
                current.right = newNode;
                return;
            }
            queue.add(current.left);
            queue.add(current.right);
        }
    }

    public boolean search(int value) {
        if (root == null) {
            return false;
        }
        Queue<TreeNode> queue = new LinkedList<>();
        queue.add(root);
        while (!queue.isEmpty()) {
            TreeNode current = queue.poll();
            if (current.data == value) {
                return true;
            }
            if (current.left != null) {
                queue.add(current.left);
            }
            if (current.right != null) {
                queue.add(current.right);
            }
        }
        return false;
    }

    public int countNodes() {
        return countNodesRecursive(root);
    }

    private int countNodesRecursive(TreeNode node) {
        if (node == null) {
            return 0;
        }
        return 1 + countNodesRecursive(node.left) + countNodesRecursive(node.right);
    }

    /**
     * Level-based height: empty = 0, single node = 1.
     */
    public int height() {
        return heightRecursive(root);
    }

    private int heightRecursive(TreeNode node) {
        if (node == null) {
            return 0;
        }
        return Math.max(heightRecursive(node.left), heightRecursive(node.right)) + 1;
    }

    /**
     * Edge-based height: empty = -1, single node = 0.
     */
    public int edgeHeight() {
        return isEmpty() ? -1 : height() - 1;
    }

    /**
     * Strict (proper) binary tree: every node has either 0 or 2 children.
     */
    public boolean isStrictBinary() {
        return isStrictRecursive(root);
    }

    private boolean isStrictRecursive(TreeNode node) {
        if (node == null || (node.left == null && node.right == null)) {
            return true;
        }
        if (node.left != null && node.right != null) {
            return isStrictRecursive(node.left) && isStrictRecursive(node.right);
        }
        return false;
    }

    /**
     * Full (perfect) binary tree: all levels are completely filled ({@code nodes == 2^h - 1}).
     */
    public boolean isFullBinary() {
        int h = height();
        if (h == 0) {
            return true;
        }
        int expected = (1 << h) - 1;
        return countNodes() == expected;
    }

    /**
     * Complete binary tree: all levels filled left-to-right with no gaps in level-order.
     */
    public boolean isCompleteBinary() {
        if (isEmpty()) {
            return true;
        }
        Queue<TreeNode> queue = new LinkedList<>();
        queue.add(root);
        boolean seenNull = false;
        while (!queue.isEmpty()) {
            TreeNode current = queue.poll();
            if (current == null) {
                seenNull = true;
            } else {
                if (seenNull) {
                    return false;
                }
                queue.add(current.left);
                queue.add(current.right);
            }
        }
        return true;
    }

    public void preOrder() {
        System.out.print("Pre-Order   : ");
        if (isEmpty()) {
            System.out.println("(empty)");
            return;
        }
        preOrderRecursive(root);
        System.out.println();
    }

    private void preOrderRecursive(TreeNode node) {
        if (node != null) {
            System.out.print(node.data + " ");
            preOrderRecursive(node.left);
            preOrderRecursive(node.right);
        }
    }

    public void inOrder() {
        System.out.print("In-Order    : ");
        if (isEmpty()) {
            System.out.println("(empty)");
            return;
        }
        inOrderRecursive(root);
        System.out.println();
    }

    private void inOrderRecursive(TreeNode node) {
        if (node != null) {
            inOrderRecursive(node.left);
            System.out.print(node.data + " ");
            inOrderRecursive(node.right);
        }
    }

    public void postOrder() {
        System.out.print("Post-Order  : ");
        if (isEmpty()) {
            System.out.println("(empty)");
            return;
        }
        postOrderRecursive(root);
        System.out.println();
    }

    private void postOrderRecursive(TreeNode node) {
        if (node != null) {
            postOrderRecursive(node.left);
            postOrderRecursive(node.right);
            System.out.print(node.data + " ");
        }
    }

    public void levelOrder() {
        System.out.print("Level-Order : ");
        if (isEmpty()) {
            System.out.println("(empty)");
            return;
        }
        Queue<TreeNode> queue = new LinkedList<>();
        queue.add(root);
        while (!queue.isEmpty()) {
            TreeNode current = queue.poll();
            System.out.print(current.data + " ");
            if (current.left != null) {
                queue.add(current.left);
            }
            if (current.right != null) {
                queue.add(current.right);
            }
        }
        System.out.println();
    }
}
