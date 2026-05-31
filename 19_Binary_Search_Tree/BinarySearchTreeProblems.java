import java.util.*;

public class BinarySearchTreeProblems {
    // Insert, search, floor, ceil style BST utilities.
    public static class TreeNode {
        int data;
        TreeNode left;
        TreeNode right;

        TreeNode(int data) {
            this.data = data;
        }
    }

    public static TreeNode insert(TreeNode root, int value) {
        if (root == null) return new TreeNode(value);
        if (value < root.data) root.left = insert(root.left, value);
        else if (value > root.data) root.right = insert(root.right, value);
        return root;
    }

    public static boolean search(TreeNode root, int value) {
        while (root != null) {
            if (root.data == value) return true;
            root = value < root.data ? root.left : root.right;
        }
        return false;
    }

    public static TreeNode delete(TreeNode root, int value) {
        if (root == null) return null;
        if (value < root.data) root.left = delete(root.left, value);
        else if (value > root.data) root.right = delete(root.right, value);
        else {
            if (root.left == null) return root.right;
            if (root.right == null) return root.left;
            TreeNode successor = root.right;
            while (successor.left != null) successor = successor.left;
            root.data = successor.data;
            root.right = delete(root.right, successor.data);
        }
        return root;
    }

    public static Integer floor(TreeNode root, int value) {
        Integer answer = null;
        while (root != null) {
            if (root.data == value) return value;
            if (root.data < value) {
                answer = root.data;
                root = root.right;
            } else {
                root = root.left;
            }
        }
        return answer;
    }

    public static Integer ceil(TreeNode root, int value) {
        Integer answer = null;
        while (root != null) {
            if (root.data == value) return value;
            if (root.data > value) {
                answer = root.data;
                root = root.left;
            } else {
                root = root.right;
            }
        }
        return answer;
    }

    public static int kthSmallest(TreeNode root, int k) {
        Deque<TreeNode> stack = new ArrayDeque<>();
        while (root != null || !stack.isEmpty()) {
            while (root != null) {
                stack.push(root);
                root = root.left;
            }
            root = stack.pop();
            if (--k == 0) return root.data;
            root = root.right;
        }
        throw new IllegalArgumentException("k is larger than the tree size");
    }

    public static TreeNode lca(TreeNode root, int a, int b) {
        while (root != null) {
            if (a < root.data && b < root.data) root = root.left;
            else if (a > root.data && b > root.data) root = root.right;
            else return root;
        }
        return null;
    }
}
