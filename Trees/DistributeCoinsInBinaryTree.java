
public class DistributeCoinsInBinaryTree {

    static class TreeNode {
        int val;
        TreeNode left, right;

        TreeNode(int val) {
            this.val = val;
        }
    }

    static int moves;

    public static int distributeCoins(TreeNode root) {
        moves = 0;
        dfs(root);
        return moves;
    }

    private static int dfs(TreeNode node) {

        if (node == null) {
            return 0;
        }

        int leftBalance = dfs(node.left);
        int rightBalance = dfs(node.right);

        moves += Math.abs(leftBalance);
        moves += Math.abs(rightBalance);

        return node.val + leftBalance + rightBalance - 1;
    }

    public static void main(String[] args) {

        TreeNode root = new TreeNode(3);
        root.left = new TreeNode(0);
        root.right = new TreeNode(0);

        System.out.println(
            "Minimum Moves: " + distributeCoins(root)
        );
    }
}
