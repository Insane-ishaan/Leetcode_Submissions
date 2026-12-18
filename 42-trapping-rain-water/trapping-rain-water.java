class Solution {
    public int trap(int[] height) {
        Stack<Integer> st = new Stack<>();
        int ans = 0;

        for (int i = 0; i < height.length; i++) {
            while (!st.isEmpty() && height[st.peek()] < height[i]) {
                int bottom = st.pop();
                if (st.isEmpty()) {
                    break;
                }

                int left = st.peek();
                int right = i;
                int width = right - left - 1;
                int depth = Math.min(height[left], height[right]) - height[bottom];
                ans += (width * depth);
            }

            st.push(i);
        }

        return ans;
    }
}