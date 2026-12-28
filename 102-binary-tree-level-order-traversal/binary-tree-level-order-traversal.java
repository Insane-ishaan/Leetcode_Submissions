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
    public List<List<Integer>> levelOrder(TreeNode root) {
        if (root == null)
            return new ArrayList<>();

        Queue<TreeNode> q = new LinkedList<>();
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> currLevel = new ArrayList<>();

        q.offer(root);
        q.offer(null);

        while (!q.isEmpty()) {
            TreeNode currNode = q.poll();

            if (currNode == null) {
                ans.add(currLevel);
                currLevel = new ArrayList<>();

                if (q.isEmpty()) {
                    break;
                } else {
                    q.offer(null);
                }

            } else {
                currLevel.add(currNode.val);

                if (currNode.left != null) {
                    q.offer(currNode.left);
                }

                if (currNode.right != null) {
                    q.offer(currNode.right);
                }
            }
        }

        return ans;
    }
}