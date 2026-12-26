
import java.util.*;

public class CheckCompletenessOfBinaryTree {

    static class TreeNode {
        int val;
        TreeNode left, right;

        TreeNode(int val) {
            this.val = val;
        }
    }

    public static boolean isCompleteTree(TreeNode root) {

        if (root == null) return true;

        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);

        boolean foundNull = false;

        while (!queue.isEmpty()) {

            TreeNode current = queue.poll();

            if (current == null) {
                foundNull = true;
            } else {

                if (foundNull) {
                    return false;
                }

                queue.offer(current.left);
                queue.offer(current.right);
            }
        }

        return true;
    }

    public static void main(String[] args) {

        TreeNode root = new TreeNode(1);

        root.left = new TreeNode(2);
        root.right = new TreeNode(3);

        root.left.left = new TreeNode(4);
        root.left.right = new TreeNode(5);
        root.right.left = new TreeNode(6);

        System.out.println(
            "Is Complete Binary Tree: " + isCompleteTree(root)
        );
    }
}
