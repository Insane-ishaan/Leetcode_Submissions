class Solution {
    private Stack<Integer> st;

    private int[] findNSR(int[] h) {
        st.clear();
        int NSR[] = new int[h.length];
        for (int i = h.length - 1; i >= 0; i--) {
            while (!st.isEmpty() && h[st.peek()] >= h[i]) {
                st.pop();
            }

            NSR[i] = st.isEmpty() ? h.length : st.peek();
            st.push(i);
        }

        return NSR;
    }

    private int[] findNSL(int[] h) {
        st.clear();
        int NSL[] = new int[h.length];
        for (int i = 0; i < h.length; i++) {
            while (!st.isEmpty() && h[st.peek()] >= h[i]) {
                st.pop();
            }

            NSL[i] = st.isEmpty() ? -1 : st.peek();
            st.push(i);
        }

        return NSL;
    }

    private int helper(int[] h) {
        int area = 0;
        int NSR[] = findNSR(h);
        int NSL[] = findNSL(h);

        for (int i = 0; i < h.length; i++) {
            int height = h[i];
            int width = NSR[i] - NSL[i] - 1;
            area = Math.max(area, height * width);
        }

        return area;
    }

    public int maximalRectangle(char[][] matrix) {
        st = new Stack<>();
        int[][] hts = new int[matrix.length][matrix[0].length];
        for (int i = 0; i < matrix[0].length; i++) {
            hts[0][i] = matrix[0][i] == '1' ? 1 : 0;
        }

        for (int i = 1; i < matrix.length; i++) {
            for (int j = 0; j < matrix[0].length; j++) {
                if (matrix[i][j] == '1') {
                    hts[i][j] = hts[i - 1][j] + 1;
                } else {
                    hts[i][j] = matrix[i][j] == '1' ? 1 : 0;
                }
            }
        }

        int area = 0;
        for (int i = 0; i < hts.length; i++) {
            area = Math.max(area, helper(hts[i]));
        }

        return area;
    }
}