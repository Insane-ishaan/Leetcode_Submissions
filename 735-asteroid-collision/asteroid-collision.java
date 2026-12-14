class Solution {
    public int[] asteroidCollision(int[] ast) {
        Stack<Integer> st = new Stack<>();

        for (int el : ast) {
            while (!st.isEmpty() && st.peek() > 0 && el < 0) {
                int col = st.peek() + el;

                if (col == 0) {
                    st.pop();
                    el = 0;
                } else if (col < 0) {
                    st.pop();
                } else {
                    el = 0;
                }
            }

            if (el != 0) {
                st.push(el);
            }
        }

        Collections.reverse(st);
        int ans[] = new int[st.size()];
        int i = 0;
        while (!st.isEmpty()) {
            ans[i++] = st.pop();
        }

        return ans;
    }
}