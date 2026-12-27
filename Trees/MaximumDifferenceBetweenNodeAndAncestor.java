
public class MaximumDifferenceBetweenNodeAndAncestor {

    static class TreeNode {
        int val;
        TreeNode left, right;

        TreeNode(int val) {
            this.val = val;
        }
    }

    public static int maxAncestorDiff(TreeNode root) {

        if (root == null) {
            return 0;
        }

        return dfs(root, root.val, root.val);
    }

    private static int dfs(TreeNode node, int min, int max) {

        if (node == null) {
            return max - min;
        }

        min = Math.min(min, node.val);
        max = Math.max(max, node.val);

        int left = dfs(node.left, min, max);
        int right = dfs(node.right, min, max);

        return Math.max(left, right);
    }

    public static void main(String[] args) {

        TreeNode root = new TreeNode(8);

        root.left = new TreeNode(3);
        root.right = new TreeNode(10);

        root.left.left = new TreeNode(1);
        root.left.right = new TreeNode(6);

        root.right.right = new TreeNode(14);

        System.out.println(
            "Maximum Ancestor Difference: " + maxAncestorDiff(root)
        );
    }
}
