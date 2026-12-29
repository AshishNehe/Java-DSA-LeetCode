import java.util.*;

public class DeleteNodesAndReturnForest {

    static class TreeNode {
        int val;
        TreeNode left, right;

        TreeNode(int val) {
            this.val = val;
        }
    }

    private static Set<Integer> deleteSet;
    private static List<TreeNode> result;

    public static List<TreeNode> delNodes(TreeNode root, int[] to_delete) {

        deleteSet = new HashSet<>();
        result = new ArrayList<>();

        for (int value : to_delete) {
            deleteSet.add(value);
        }

        root = dfs(root);

        if (root != null) {
            result.add(root);
        }

        return result;
    }

    private static TreeNode dfs(TreeNode node) {

        if (node == null) {
            return null;
        }

        node.left = dfs(node.left);
        node.right = dfs(node.right);

        if (deleteSet.contains(node.val)) {

            if (node.left != null) {
                result.add(node.left);
            }

            if (node.right != null) {
                result.add(node.right);
            }

            return null;
        }

        return node;
    }

    public static void main(String[] args) {

        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(2);
        root.right = new TreeNode(3);
        root.left.left = new TreeNode(4);
        root.right.left = new TreeNode(5);
        root.right.right = new TreeNode(6);

        int[] toDelete = {3, 5};

        List<TreeNode> forest = delNodes(root, toDelete);

        System.out.print("Forest roots: ");

        for (TreeNode tree : forest) {
            System.out.print(tree.val + " ");
        }
    }
}
