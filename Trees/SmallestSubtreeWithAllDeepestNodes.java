
import java.util.*;

public class SmallestSubtreeWithAllDeepestNodes {

    static class TreeNode {
        int val;
        TreeNode left, right;

        TreeNode(int val) {
            this.val = val;
        }
    }

    static class Result {
        TreeNode node;
        int depth;

        Result(TreeNode node, int depth) {
            this.node = node;
            this.depth = depth;
        }
    }

    public static TreeNode subtreeWithAllDeepest(TreeNode root) {
        return dfs(root).node;
    }

    private static Result dfs(TreeNode node) {

        if (node == null) {
            return new Result(null, 0);
        }

        Result left = dfs(node.left);
        Result right = dfs(node.right);

        if (left.depth > right.depth) {
            return new Result(left.node, left.depth + 1);
        }

        if (right.depth > left.depth) {
            return new Result(right.node, right.depth + 1);
        }

        return new Result(node, left.depth + 1);
    }

    public static void main(String[] args) {

        TreeNode root = new TreeNode(3);

        root.left = new TreeNode(5);
        root.right = new TreeNode(1);

        root.left.left = new TreeNode(6);
        root.left.right = new TreeNode(2);

        root.right.left = new TreeNode(0);
        root.right.right = new TreeNode(8);

        root.left.right.left = new TreeNode(7);
        root.left.right.right = new TreeNode(4);

        TreeNode answer = subtreeWithAllDeepest(root);

        System.out.println("Smallest Subtree Root: " + answer.val);
    }
}
