import java.util.*;

public class AllNodesDistanceKInBinaryTree {

    static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode(int val) {
            this.val = val;
        }
    }

    private static Map<TreeNode, TreeNode> parentMap;

    public static List<Integer> distanceK(
            TreeNode root, TreeNode target, int k) {

        List<Integer> result = new ArrayList<>();

        parentMap = new HashMap<>();

        // Step 1: Build parent map
        buildParentMap(root, null);

        // Step 2: BFS from target
        Queue<TreeNode> queue = new LinkedList<>();
        Set<TreeNode> visited = new HashSet<>();

        queue.offer(target);
        visited.add(target);

        int distance = 0;

        while (!queue.isEmpty()) {

            int size = queue.size();

            if (distance == k) {
                for (TreeNode node : queue) {
                    result.add(node.val);
                }
                break;
            }

            for (int i = 0; i < size; i++) {

                TreeNode current = queue.poll();

                // Left child
                if (current.left != null &&
                        visited.add(current.left)) {
                    queue.offer(current.left);
                }

                // Right child
                if (current.right != null &&
                        visited.add(current.right)) {
                    queue.offer(current.right);
                }

                // Parent
                TreeNode parent = parentMap.get(current);

                if (parent != null && visited.add(parent)) {
                    queue.offer(parent);
                }
            }

            distance++;
        }

        return result;
    }

    private static void buildParentMap(
            TreeNode node, TreeNode parent) {

        if (node == null) {
            return;
        }

        parentMap.put(node, parent);

        buildParentMap(node.left, node);
        buildParentMap(node.right, node);
    }

    public static void main(String[] args) {

        TreeNode root = new TreeNode(3);

        root.left = new TreeNode(5);
        root.right = new TreeNode(1);

        root.left.left = new TreeNode(6);
        root.left.right = new TreeNode(2);

        root.right.left = new TreeNode(0);
        root.right.right = new TreeNode(8);

        root.left.right.left = new TreeNode(7);
        root.left.right.right = new TreeNode(4);

        TreeNode target = root.left;

        System.out.println(
                "Nodes at Distance K: " +
                distanceK(root, target, 2)
        );
    }
}
