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
        List<Integer> ls;
        q.offer(root);

        while (!q.isEmpty()) {
            int size = q.size();
            ls = new ArrayList<>();

            for (int i = 0; i < size; i++) {
                TreeNode currNode = q.poll();
                ls.add(currNode.val);
                if (currNode.left != null) {
                    q.offer(currNode.left);
                }

                if (currNode.right != null) {
                    q.offer(currNode.right);
                }
            }
            ans.add(ls);
        }
    }

    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        if(root == null) return new ArrayList<>();
        ans = new ArrayList<>();
        helper(root);

        for (int i = 1; i < ans.size(); i += 2) {
            List<Integer> list = ans.get(i);
            Collections.reverse(list);
        }

        return ans;
    }
}