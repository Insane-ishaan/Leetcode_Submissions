/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    private boolean helper(TreeNode root1, TreeNode root2) {
        if (root1 == null && root2 == null) {
            return true;
        }

        if (root1 == null) {
            return false;
        }

        if (root2 == null) {
            return false;
        }

        if (root1.val != root2.val) {
            return false;
        }

        boolean leftr1 = helper(root1.left, root2.right);
        boolean rightr1 = helper(root1.right, root2.left);

        return leftr1 && rightr1;
    }

    public boolean isSymmetric(TreeNode root) {
        return helper(root, root);
    }
}