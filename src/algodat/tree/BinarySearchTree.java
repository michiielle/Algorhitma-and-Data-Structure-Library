package algodat.tree;

/**
 * Binary Search Tree extending {@link BinaryTree}.
 * Preserves BST ordering ({@code left < node < right}), ignores duplicates,
 * and supports leaf, 1-child, and 2-children deletion via inorder successor.
 */
public class BinarySearchTree extends BinaryTree {

    public BinarySearchTree() {
        super();
    }

    @Override
    public void insert(int value) {
        TreeNode newNode = new TreeNode(value);
        if (root == null) {
            root = newNode;
            return;
        }
        TreeNode current = root;
        TreeNode parent = null;
        while (current != null) {
            parent = current;
            if (value < current.data) {
                current = current.left;
            } else if (value > current.data) {
                current = current.right;
            } else {
                System.out.println("Duplicate value " + value + " ignored.");
                return;
            }
        }
        if (value < parent.data) {
            parent.left = newNode;
        } else {
            parent.right = newNode;
        }
    }

    @Override
    public boolean search(int value) {
        TreeNode current = root;
        while (current != null) {
            if (value == current.data) {
                return true;
            }
            current = (value < current.data) ? current.left : current.right;
        }
        return false;
    }

    public int findMin() {
        if (isEmpty()) {
            throw new IllegalStateException("BST is empty: cannot findMin.");
        }
        TreeNode current = root;
        while (current.left != null) {
            current = current.left;
        }
        return current.data;
    }

    public int findMax() {
        if (isEmpty()) {
            throw new IllegalStateException("BST is empty: cannot findMax.");
        }
        TreeNode current = root;
        while (current.right != null) {
            current = current.right;
        }
        return current.data;
    }

    /**
     * Deletes {@code value} if present (handles leaf, 1-child, and 2-children cases).
     *
     * @return {@code true} if the value was found and removed, {@code false} otherwise
     */
    public boolean delete(int value) {
        boolean[] deleted = {false};
        root = deleteRecursive(root, value, deleted);
        return deleted[0];
    }

    private TreeNode deleteRecursive(TreeNode node, int value, boolean[] deleted) {
        if (node == null) {
            return null;
        }
        if (value < node.data) {
            node.left = deleteRecursive(node.left, value, deleted);
        } else if (value > node.data) {
            node.right = deleteRecursive(node.right, value, deleted);
        } else {
            deleted[0] = true;
            // Case 1: Leaf node
            if (node.left == null && node.right == null) {
                return null;
            }
            // Case 2: One child
            if (node.left == null) {
                return node.right;
            }
            if (node.right == null) {
                return node.left;
            }
            // Case 3: Two children (replace with inorder successor)
            TreeNode successor = node.right;
            while (successor.left != null) {
                successor = successor.left;
            }
            node.data = successor.data;
            node.right = deleteRecursive(node.right, successor.data, new boolean[1]);
        }
        return node;
    }
}
