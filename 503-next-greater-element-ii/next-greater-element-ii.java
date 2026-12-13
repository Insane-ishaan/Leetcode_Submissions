class Solution {
    public int[] nextGreaterElements(int[] nums) {
        Stack<Integer> st = new Stack<>();
        int len = nums.length;
        int ans[] = new int[len];

        int i = (2 * len) - 1;
        while (i >= 0) {
            int idx = i % len;
            while (!st.isEmpty() && nums[idx] >= st.peek()) {
                st.pop();
            }

            if (st.isEmpty()) {
                ans[idx] = -1;
            } else {
                ans[idx] = st.peek();
            }

            st.push(nums[idx]);
            i--;
        }

        return ans;
    }
}