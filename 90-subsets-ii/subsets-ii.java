class Solution {
    private List<List<Integer>> ans;

    private void helper(int[] n, List<Integer> list, int len, int idx) {
        ans.add(new ArrayList<>(list));

        for (int i = idx; i < len; i++) {
            if (i > idx && n[i] == n[i - 1])
                continue;
            list.add(n[i]);
            helper(n, list, len, i + 1);
            list.remove(list.size() - 1);
        }
    }

    public List<List<Integer>> subsetsWithDup(int[] nums) {
        ans = new ArrayList<>();
        Arrays.sort(nums);
        helper(nums, new ArrayList<>(), nums.length, 0);
        return ans;
    }
}