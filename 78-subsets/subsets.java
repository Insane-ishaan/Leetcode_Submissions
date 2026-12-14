class Solution {
    private List<List<Integer>> ans;
    private int len;

    private void helper(int[] nums, int idx, List<Integer> list) {
        if (idx >= len) {
            ans.add(new ArrayList<>(list));
            return;
        }

        //take
        list.add(nums[idx]);
        helper(nums, idx + 1, list);
        //skip
        list.remove(list.size() - 1);
        helper(nums, idx + 1, list);
    }

    public List<List<Integer>> subsets(int[] nums) {
        ans = new ArrayList<>();
        len = nums.length;
        helper(nums, 0, new ArrayList<>());
        return ans;
    }
}