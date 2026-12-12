class Solution {
    public boolean canAliceWin(int[] nums) {
        int diff = 0;

        for (int i = 0; i < nums.length; i++) {
            if (nums[i] > 9) {
                diff += nums[i];
            } else {
                diff -= nums[i];
            }
        }

        return diff != 0;
    }
}