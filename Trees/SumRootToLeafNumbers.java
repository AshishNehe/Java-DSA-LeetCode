public class SumRootToLeafNumbers {

    static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode(int val) {
            this.val = val;
        }
    }

    public static int sumNumbers(TreeNode root) {
        return dfs(root, 0);
    }

    private static int dfs(TreeNode node, int currentNumber) {

        if (node == null) {
            return 0;
        }

        currentNumber = currentNumber * 10 + node.val;

        // Check whether the current node is a leaf
        if (node.left == null && node.right == null) {
            return currentNumber;
        }

        int leftSum = dfs(node.left, currentNumber);
        int rightSum = dfs(node.right, currentNumber);

        return leftSum + rightSum;
    }

    public static void main(String[] args) {

        TreeNode root = new TreeNode(4);

        root.left = new TreeNode(9);
        root.right = new TreeNode(0);

        root.left.left = new TreeNode(5);
        root.left.right = new TreeNode(1);

        System.out.println(
            "Sum of Root-to-Leaf Numbers: " + sumNumbers(root)
        );
    }
}
