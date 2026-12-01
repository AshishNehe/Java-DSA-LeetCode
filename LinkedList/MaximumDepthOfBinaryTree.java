
public class MaximumDepthOfBinaryTree {

    static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode(int val) {
            this.val = val;
        }
    }

    public static int maxDepth(TreeNode root) {

        // Base condition
        if (root == null) {
            return 0;
        }

        // Find depth of left subtree
        int left = maxDepth(root.left);

        // Find depth of right subtree
        int right = maxDepth(root.right);

        // Return maximum depth
        return 1 + Math.max(left, right);
    }

    public static void main(String[] args) {

        TreeNode root = new TreeNode(3);
        root.left = new TreeNode(9);
        root.right = new TreeNode(20);
        root.right.left = new TreeNode(15);
        root.right.right = new TreeNode(7);

        System.out.println("Maximum Depth: " + maxDepth(root));
    }
}
