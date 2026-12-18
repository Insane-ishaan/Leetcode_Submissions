class Solution {
    public int trap(int[] height) {
        int len = height.length;
        int rMax[] = new int[len];
        int lMax[] = new int[len];
        rMax[len - 1] = height[len - 1];
        lMax[0] = height[0];

        for (int i = 1, j = len - 2; i < len && j >= 0; i++, j--) {
            lMax[i] = Math.max(lMax[i - 1], height[i]);
            rMax[j] = Math.max(height[j], rMax[j + 1]);
        }

        int ans = 0;
        for (int i = 0; i < len; i++) {
            int minH = Math.min(rMax[i], lMax[i]);
            int depth = height[i];
            ans += (minH - depth);
        }

        return ans;
    }
}