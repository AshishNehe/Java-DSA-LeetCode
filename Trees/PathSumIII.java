import java.util.*;

public class PathSumIII {

    static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode(int val) {
            this.val = val;
        }
    }

    public static int pathSum(TreeNode root, int targetSum) {
        Map<Long, Integer> map = new HashMap<>();
        map.put(0L, 1);

        return dfs(root, 0L, targetSum, map);
    }

    private static int dfs(
            TreeNode node,
            long currentSum,
            int targetSum,
            Map<Long, Integer> map) {

        if (node == null) {
            return 0;
        }

        currentSum += node.val;

        int count = map.getOrDefault(
                currentSum - targetSum, 0);

        map.put(
                currentSum,
                map.getOrDefault(currentSum, 0) + 1);

        count += dfs(node.left, currentSum, targetSum, map);
        count += dfs(node.right, currentSum, targetSum, map);

        map.put(currentSum, map.get(currentSum) - 1);

        return count;
    }

    public static void main(String[] args) {

        TreeNode root = new TreeNode(10);
        root.left = new TreeNode(5);
        root.right = new TreeNode(-3);

        root.left.left = new TreeNode(3);
        root.left.right = new TreeNode(2);
        root.right.right = new TreeNode(11);

        root.left.left.left = new TreeNode(3);
        root.left.left.right = new TreeNode(-2);
        root.left.right.right = new TreeNode(1);

        int targetSum = 8;

        System.out.println(
                "Number of Paths: " + pathSum(root, targetSum));
    }
}
