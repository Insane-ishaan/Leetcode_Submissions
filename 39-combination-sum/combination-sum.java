class Solution {
    private List<List<Integer>> ans;

    private void helper(int[] c, List<Integer> list, int len, int t, int i) {
        if (t == 0) {
            ans.add(new ArrayList<>(list));
            return;
        }

        if (i >= len || t < 0) {
            return;
        }

        if (t >= c[i]) {
            list.add(c[i]);
            helper(c, list, len, t - c[i], i);
            list.remove(list.size() - 1);
        }

        helper(c, list, len, t, i + 1);
    }

    public List<List<Integer>> combinationSum(int[] can, int t) {
        int len = can.length;
        if (len <= 1) {
            return new ArrayList<>();
        }
        ans = new ArrayList<>();
        helper(can, new ArrayList<>(), len, t, 0);
        return ans;
    }
}