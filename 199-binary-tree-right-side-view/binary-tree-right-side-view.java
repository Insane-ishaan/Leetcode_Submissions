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
    private List<Integer> ans;

    private void buildBfs(TreeNode root) {
        if (root == null)
            return;

        Queue<TreeNode> q = new LinkedList<>();
        q.offer(root);

        while (!q.isEmpty()) {
            int size = q.size();

            for (int i = 0; i < size; i++) {
                TreeNode curr = q.poll();

                if (i == 0) {
                    ans.add(curr.val);
                }

                if (curr.right != null) {
                    q.offer(curr.right);
                }

                if (curr.left != null) {
                    q.offer(curr.left);
                }
            }
        }
    }

    public List<Integer> rightSideView(TreeNode root) {
        ans = new ArrayList<>();
        buildBfs(root);
        return ans;
    }
}