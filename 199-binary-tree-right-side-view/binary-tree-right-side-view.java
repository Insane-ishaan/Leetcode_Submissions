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
    private class Info {
        TreeNode node;
        int hd;

        public Info(TreeNode node, int hd) {
            this.node = node;
            this.hd = hd;
        }
    }

    private List<Integer> ans;

    private void buildBfs(TreeNode root) {
        if (root == null)
            return;

        Queue<Info> q = new LinkedList<>();
        Map<Integer, Integer> mp = new HashMap<>();

        q.offer(new Info(root,0));
        mp.put(q.peek().hd, q.peek().node.val);

        int min = 0, max = 0;

        while (!q.isEmpty()) {
            int size = q.size();

            for (int i = 0; i < size; i++) {
                Info curr = q.poll();

                if (!mp.containsKey(curr.hd)) {
                    mp.put(curr.hd, curr.node.val);
                }

                if (curr.node.right != null) {
                    q.offer(new Info(curr.node.right, curr.hd + 1));
                    max = Math.max(max, curr.hd + 1);
                }

                if (curr.node.left != null) {
                    q.offer(new Info(curr.node.left, curr.hd + 1));
                    max = Math.max(max, curr.hd + 1);
                }
            }
        }

        for (int i = min; i <= max; i++) {
            ans.add(mp.get(i));
        }
    }

    public List<Integer> rightSideView(TreeNode root) {
        ans = new ArrayList<>();
        buildBfs(root);
        return ans;
    }
}