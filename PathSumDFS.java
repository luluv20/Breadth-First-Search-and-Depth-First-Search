public class PathSumDFS {

    public boolean hasPathSum(TreeNode root, int targetSum) {

        if (root == null) {
            return false;
        }

        if (root.left == null && root.right == null) {
            return targetSum == root.val;
        }

        int newSum = targetSum - root.val;

        return hasPathSum(root.left, newSum) ||
               hasPathSum(root.right, newSum);
    }
}