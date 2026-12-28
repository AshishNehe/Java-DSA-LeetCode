
import java.util.*;

public class MaximumLevelSumOfBinaryTree {

    static class TreeNode {
        int val;
        TreeNode left, right;

        TreeNode(int val) {
            this.val = val;
        }
    }

    public static int maxLevelSum(TreeNode root) {

        if (root == null) return 0;

        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);

        int maxSum = Integer.MIN_VALUE;
        int answer = 0;
        int level = 0;

        while (!queue.isEmpty()) {

            level++;

            int size = queue.size();
            int currentSum = 0;

            for (int i = 0; i < size; i++) {

                TreeNode node = queue.poll();

                currentSum += node.val;

                if (node.left != null) {
                    queue.offer(node.left);
                }

                if (node.right != null) {
                    queue.offer(node.right);
                }
            }

            if (currentSum > maxSum) {
                maxSum = currentSum;
                answer = level;
            }
        }

        return answer;
    }

    public static void main(String[] args) {

        TreeNode root = new TreeNode(1);

        root.left = new TreeNode(7);
        root.right = new TreeNode(0);

        root.left.left = new TreeNode(7);
        root.left.right = new TreeNode(-8);

        System.out.println(
            "Maximum Level Sum: " + maxLevelSum(root)
        );
    }
}
