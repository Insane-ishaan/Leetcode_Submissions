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
    private List<List<Integer>> ans;

    class NodeWithColRow {
        TreeNode node;
        int row;
        int col;

        public NodeWithColRow(TreeNode node, int row, int col) {
            this.node = node;
            this.row = row;
            this.col = col;
        }
    }

    private void buildDfs(TreeNode root) {
        List<NodeWithColRow> list = new ArrayList<>();
        Queue<NodeWithColRow> q = new LinkedList<>();
        q.offer(new NodeWithColRow(root, 0, 0));

        while (!q.isEmpty()) {
            int size = q.size();

            for (int i = 0; i < size; i++) {
                NodeWithColRow currNode = q.poll();
                list.add(new NodeWithColRow(currNode.node, currNode.row, currNode.col));

                if (currNode.node.left != null) {
                    q.offer(new NodeWithColRow(currNode.node.left, currNode.row + 1, currNode.col - 1));
                }

                if (currNode.node.right != null) {
                    q.offer(new NodeWithColRow(currNode.node.right, currNode.row + 1, currNode.col + 1));
                }
            }

            Collections.sort(list, (a, b) -> {
                if (a.col != b.col) {
                    return a.col - b.col;
                }

                if (a.row != b.row) {
                    return a.row - b.row;
                }

                return a.node.val - b.node.val;
            });
        }

        helper(list);
    }

    private void helper(List<NodeWithColRow> list) {
        List<Integer> subList;
        int i = 0;

        while (i < list.size()) {
            subList = new ArrayList<>();

            while (i < list.size()) {
                NodeWithColRow currNode = list.get(i);
                subList.add(currNode.node.val);
                if (i == list.size() - 1 || (currNode.col != list.get(i + 1).col)) {
                    break;
                }
                i++;
            }
            ans.add(subList);
            i++;
        }
    }

    public List<List<Integer>> verticalTraversal(TreeNode root) {
        ans = new ArrayList<>();
        buildDfs(root);
        return ans;
    }
}