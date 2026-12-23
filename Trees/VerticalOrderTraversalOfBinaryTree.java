import java.util.*;

public class VerticalOrderTraversalOfBinaryTree {

    static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode(int val) {
            this.val = val;
        }
    }

    static class NodeInfo {
        int row;
        int col;
        int value;

        NodeInfo(int row, int col, int value) {
            this.row = row;
            this.col = col;
            this.value = value;
        }
    }

    public static List<List<Integer>> verticalTraversal(TreeNode root) {

        List<NodeInfo> nodes = new ArrayList<>();

        dfs(root, 0, 0, nodes);

        // Sort by column, row, and value
        nodes.sort((a, b) -> {

            if (a.col != b.col) {
                return Integer.compare(a.col, b.col);
            }

            if (a.row != b.row) {
                return Integer.compare(a.row, b.row);
            }

            return Integer.compare(a.value, b.value);
        });

        List<List<Integer>> result = new ArrayList<>();

        int previousCol = Integer.MIN_VALUE;

        for (NodeInfo node : nodes) {

            if (node.col != previousCol) {
                result.add(new ArrayList<>());
                previousCol = node.col;
            }

            result.get(result.size() - 1).add(node.value);
        }

        return result;
    }

    private static void dfs(
            TreeNode node,
            int row,
            int col,
            List<NodeInfo> nodes) {

        if (node == null) {
            return;
        }

        nodes.add(new NodeInfo(row, col, node.val));

        dfs(node.left, row + 1, col - 1, nodes);
        dfs(node.right, row + 1, col + 1, nodes);
    }

    public static void main(String[] args) {

        TreeNode root = new TreeNode(3);

        root.left = new TreeNode(9);
        root.right = new TreeNode(20);

        root.right.left = new TreeNode(15);
        root.right.right = new TreeNode(7);

        System.out.println(verticalTraversal(root));
    }
}
