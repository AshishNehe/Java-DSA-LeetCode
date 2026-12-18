import java.util.*;

public class ConstructBinaryTreeFromInorderAndPostorder {

    static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode(int val) {
            this.val = val;
        }
    }

    private static Map<Integer, Integer> inorderMap;
    private static int postorderIndex;

    public static TreeNode buildTree(int[] inorder, int[] postorder) {
        inorderMap = new HashMap<>();
        postorderIndex = postorder.length - 1;

        for (int i = 0; i < inorder.length; i++) {
            inorderMap.put(inorder[i], i);
        }

        return construct(postorder, 0, inorder.length - 1);
    }

    private static TreeNode construct(
            int[] postorder, int left, int right) {

        if (left > right) {
            return null;
        }

        int rootValue = postorder[postorderIndex--];

        TreeNode root = new TreeNode(rootValue);

        int mid = inorderMap.get(rootValue);

        root.right = construct(postorder, mid + 1, right);
        root.left = construct(postorder, left, mid - 1);

        return root;
    }

    private static void printPreorder(TreeNode root) {
        if (root == null) {
            return;
        }

        System.out.print(root.val + " ");
        printPreorder(root.left);
        printPreorder(root.right);
    }

    public static void main(String[] args) {

        int[] inorder = {9, 3, 15, 20, 7};
        int[] postorder = {9, 15, 7, 20, 3};

        TreeNode root = buildTree(inorder, postorder);

        System.out.print("Preorder Traversal: ");
        printPreorder(root);
    }
}
