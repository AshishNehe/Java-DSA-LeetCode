
public class PathSum {

    static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode(int val) {
            this.val = val;
        }
    }

    public static boolean hasPathSum(TreeNode root, int targetSum) {

        // Base case
        if (root == null) {
            return false;
        }

        // Subtract current node value
        targetSum -= root.val;

        // Check if current node is a leaf
        if (root.left == null && root.right == null) {
            return targetSum == 0;
        }

        // Check left and right subtrees
        return hasPathSum(root.left, targetSum) ||
               hasPathSum(root.right, targetSum);
    }

    public static void main(String[] args) {

        TreeNode root = new TreeNode(5);

        root.left = new TreeNode(4);
        root.right = new TreeNode(8);

        root.left.left = new TreeNode(11);
        root.left.left.left = new TreeNode(7);
        root.left.left.right = new TreeNode(2);

        root.right.left = new TreeNode(13);
        root.right.right = new TreeNode(4);
        root.right.right.right = new TreeNode(1);

        int targetSum = 22;

        System.out.println(
            "Has Path Sum: " + hasPathSum(root, targetSum)
        );
    }
}
