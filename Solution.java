public class Solution {

    public boolean hasPathSum(TreeNode root, int targetSum) {

        if (root == null) {
            return false;
        }

        // Check if we reached a leaf
        if (root.left == null && root.right == null) {
            return targetSum == root.val;
        }

        // Subtract current value and search children
        int newSum = targetSum - root.val;

        return hasPathSum(root.left, newSum) ||
               hasPathSum(root.right, newSum);
    }
}