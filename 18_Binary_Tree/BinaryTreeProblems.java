import java.util.*;

public class BinaryTreeProblems {
    // DFS, BFS, traversals, height, diameter, level order.
    public static class TreeNode {
        int data;
        TreeNode left;
        TreeNode right;

        TreeNode(int data) {
            this.data = data;
        }
    }

    public static List<Integer> inorder(TreeNode root) {
        List<Integer> result = new ArrayList<>();
        inorder(root, result);
        return result;
    }

    private static void inorder(TreeNode root, List<Integer> result) {
        if (root == null) return;
        inorder(root.left, result);
        result.add(root.data);
        inorder(root.right, result);
    }

    public static int height(TreeNode root) {
        if (root == null) return 0;
        return 1 + Math.max(height(root.left), height(root.right));
    }

    public static int diameter(TreeNode root) {
        int[] best = new int[1];
        diameter(root, best);
        return best[0];
    }

    private static int diameter(TreeNode root, int[] best) {
        if (root == null) return 0;
        int left = diameter(root.left, best);
        int right = diameter(root.right, best);
        best[0] = Math.max(best[0], left + right + 1);
        return 1 + Math.max(left, right);
    }

    public static List<List<Integer>> levelOrder(TreeNode root) {
        List<List<Integer>> result = new ArrayList<>();
        if (root == null) return result;
        Queue<TreeNode> queue = new ArrayDeque<>();
        queue.offer(root);
        while (!queue.isEmpty()) {
            int size = queue.size();
            List<Integer> level = new ArrayList<>();
            for (int i = 0; i < size; i++) {
                TreeNode node = queue.poll();
                level.add(node.data);
                if (node.left != null) queue.offer(node.left);
                if (node.right != null) queue.offer(node.right);
            }
            result.add(level);
        }
        return result;
    }

    public static List<Integer> preorder(TreeNode root) {
        List<Integer> result = new ArrayList<>();
        preorder(root, result);
        return result;
    }

    private static void preorder(TreeNode root, List<Integer> result) {
        if (root == null) return;
        result.add(root.data);
        preorder(root.left, result);
        preorder(root.right, result);
    }

    public static List<Integer> postorder(TreeNode root) {
        List<Integer> result = new ArrayList<>();
        postorder(root, result);
        return result;
    }

    private static void postorder(TreeNode root, List<Integer> result) {
        if (root == null) return;
        postorder(root.left, result);
        postorder(root.right, result);
        result.add(root.data);
    }

    public static boolean isBalanced(TreeNode root) {
        return checkHeight(root) != -1;
    }

    private static int checkHeight(TreeNode root) {
        if (root == null) return 0;
        int left = checkHeight(root.left);
        if (left == -1) return -1;
        int right = checkHeight(root.right);
        if (right == -1) return -1;
        if (Math.abs(left - right) > 1) return -1;
        return 1 + Math.max(left, right);
    }

    public static boolean isSymmetric(TreeNode root) {
        return root == null || isMirror(root.left, root.right);
    }

    private static boolean isMirror(TreeNode a, TreeNode b) {
        if (a == null || b == null) return a == b;
        return a.data == b.data && isMirror(a.left, b.right) && isMirror(a.right, b.left);
    }

    public static List<Integer> zigzagLevelOrder(TreeNode root) {
        List<List<Integer>> levels = levelOrder(root);
        List<Integer> result = new ArrayList<>();
        for (int i = 0; i < levels.size(); i++) {
            List<Integer> level = levels.get(i);
            if (i % 2 == 1) Collections.reverse(level);
            result.addAll(level);
        }
        return result;
    }

    public static boolean hasPathSum(TreeNode root, int target) {
        if (root == null) return false;
        if (root.left == null && root.right == null) return root.data == target;
        return hasPathSum(root.left, target - root.data) || hasPathSum(root.right, target - root.data);
    }

    public static List<Integer> rightSideView(TreeNode root) {
        List<Integer> result = new ArrayList<>();
        if (root == null) return result;
        Queue<TreeNode> queue = new ArrayDeque<>();
        queue.offer(root);
        while (!queue.isEmpty()) {
            int size = queue.size();
            TreeNode rightMost = null;
            for (int i = 0; i < size; i++) {
                TreeNode node = queue.poll();
                rightMost = node;
                if (node.left != null) queue.offer(node.left);
                if (node.right != null) queue.offer(node.right);
            }
            result.add(rightMost.data);
        }
        return result;
    }

    public static boolean isSameTree(TreeNode a, TreeNode b) {
        if (a == null || b == null) return a == b;
        return a.data == b.data && isSameTree(a.left, b.left) && isSameTree(a.right, b.right);
    }
}
