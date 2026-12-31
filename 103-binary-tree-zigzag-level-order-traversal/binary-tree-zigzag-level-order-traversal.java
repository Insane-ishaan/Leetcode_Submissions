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
    List<List<Integer>> ans;

    private void helper(TreeNode root) {
        Queue<TreeNode> q = new ArrayDeque<>();
        boolean isEven = true;
        List<Integer> ls;
        q.offer(root);

        while (!q.isEmpty()) {
            int size = q.size();
            ls = new ArrayList<>();

            for (int i = 0; i < size; i++) {
                TreeNode currNode = q.poll();
                if (isEven) {
                    ls.add(currNode.val);
                } else {
                    ls.add(0, currNode.val);
                }
                if (currNode.left != null) {
                    q.offer(currNode.left);
                }

                if (currNode.right != null) {
                    q.offer(currNode.right);
                }

            }

            ans.add(ls);
            isEven = !isEven;
        }
    }

    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        if (root == null)
            return new ArrayList<>();
        ans = new ArrayList<>();
        helper(root);

        return ans;
    }
}