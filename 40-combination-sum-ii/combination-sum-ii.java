class Solution {
    private List<List<Integer>> ans;

    private void helper(int[] c, List<Integer> list, int len, int t, int idx) {
        if (t == 0) {
            ans.add(new ArrayList<>(list));
            return;
        }

        if (idx >= len || t < 0) {
            return;
        }

        for (int i = idx; i < len; i++) {
            if (i > idx && c[i] == c[i - 1]) {
                continue;
            }

            list.add(c[i]);
            helper(c, list, len, t - c[i], i + 1);
            list.remove(list.size() - 1);
        }
    }

    public List<List<Integer>> combinationSum2(int[] c, int t) {
        int len = c.length;
        ans = new ArrayList<>();
        Arrays.sort(c);
        helper(c, new ArrayList<>(), len, t, 0);
        return ans;
    }
}