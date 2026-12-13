class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        Map<Integer, Integer> mp = new HashMap<>();
        Stack<Integer> st = new Stack<>();
        st.push(nums2.length - 1);
        mp.put(nums2[nums2.length - 1], -1);
        int i = nums2.length - 2;
        while (i >= 0) {
            while (!st.isEmpty() && nums2[i] > nums2[st.peek()]) {
                st.pop();
            }

            if (st.isEmpty()) {
                mp.put(nums2[i], -1);
            } else {
                mp.put(nums2[i], nums2[st.peek()]);
            }
            st.push(i);
            i--;
        }

        int[] ans = new int[nums1.length];
        for (i = 0; i < nums1.length; i++) {
            ans[i] = mp.get(nums1[i]);
        }

        return ans;
    }
}