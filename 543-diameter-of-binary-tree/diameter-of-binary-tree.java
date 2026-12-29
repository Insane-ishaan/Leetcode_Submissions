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
    private int max;

    private int maxDiameter(TreeNode root) {
        if (root == null)
            return 0;

        int left = maxDiameter(root.left);
        int right = maxDiameter(root.right);

        max = Math.max(max, left + right);
        return 1 + Math.max(right, left);
    }

    public int diameterOfBinaryTree(TreeNode root) {
        max = 0;
        maxDiameter(root);
        return max;
    }
}