class Solution {
    List<List<Integer>> ans;

    private void helper(List<Integer> list, int sum, int len, int size, int idx) {
        if (size == len && sum == 0) {
            ans.add(new ArrayList<>(list));
            return;
        }

        if (size > len || sum < 0) {
            return;
        }

        for (int i = idx; i <= 9; i++) {
            if (list.size() > 0 && list.get(list.size() - 1) == i) {
                continue;
            }

            list.add(i);
            helper(list, sum - i, len, size + 1, i + 1);
            list.remove(list.size() - 1);
        }
    }

    public List<List<Integer>> combinationSum3(int k, int n) {
        ans = new ArrayList<>();
        helper(new ArrayList<>(), n, k, 0, 1);
        return ans;
    }
}