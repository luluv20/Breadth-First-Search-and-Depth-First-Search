import java.util.*;

public class PathSumBFS {

    public boolean hasPathSum(TreeNode root, int targetSum) {

        if (root == null) {
            return false;
        }

        Queue<TreeNode> queue = new LinkedList<>();
        Queue<Integer> sums = new LinkedList<>();

        queue.add(root);
        sums.add(root.val);

        while (!queue.isEmpty()) {

            TreeNode current = queue.remove();
            int currentSum = sums.remove();

            if (current.left == null && current.right == null) {
                if (currentSum == targetSum) {
                    return true;
                }
            }

            if (current.left != null) {
                queue.add(current.left);
                sums.add(currentSum + current.left.val);
            }

            if (current.right != null) {
                queue.add(current.right);
                sums.add(currentSum + current.right.val);
            }
        }

        return false;
    }
}