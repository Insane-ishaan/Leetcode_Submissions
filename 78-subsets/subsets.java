class Solution {
    List<List<Integer>> ans;

    private void helper(int[] nums, int idx, int len, List<Integer> list) {
        if (idx >= len) {
            ans.add(new ArrayList<>(list));
            return;
        }

        list.add(nums[idx]);
        helper(nums, idx + 1, len, list);
        list.remove(list.size() - 1);
        helper(nums, idx + 1, len, list);
    }

    public List<List<Integer>> subsets(int[] nums) {
        ans = new ArrayList<>();
        helper(nums, 0, nums.length, new ArrayList<>());
        return ans;
    }
}