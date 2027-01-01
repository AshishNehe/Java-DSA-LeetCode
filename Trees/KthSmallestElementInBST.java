
public class KthSmallestElementInBST {

    static class TreeNode {
        int val;
        TreeNode left, right;

        TreeNode(int val) {
            this.val = val;
        }
    }

    private static int count;
    private static int answer;

    public static int kthSmallest(TreeNode root, int k) {

        count = 0;
        answer = -1;

        inorder(root, k);

        return answer;
    }

    private static void inorder(TreeNode node, int k) {

        if (node == null || count >= k) {
            return;
        }

        // Visit left subtree
        inorder(node.left, k);

        // Visit current node
        count++;

        if (count == k) {
            answer = node.val;
            return;
        }

        // Visit right subtree
        inorder(node.right, k);
    }

    public static void main(String[] args) {

        TreeNode root = new TreeNode(3);

        root.left = new TreeNode(1);
        root.right = new TreeNode(4);
        root.left.right = new TreeNode(2);

        int k = 1;

        System.out.println(
            "Kth Smallest Element: " + kthSmallest(root, k)
        );
    }
}
