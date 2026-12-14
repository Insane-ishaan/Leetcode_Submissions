class Solution {
    private int[] NSL(int[] arr) {
        Stack<Integer> st = new Stack<>();
        int nsl[] = new int[arr.length];
        nsl[0] = -1;
        st.push(0);

        for (int i = 1; i < arr.length; i++) {
            while (!st.isEmpty() && arr[st.peek()] >= arr[i]) {
                st.pop();
            }

            if (st.isEmpty()) {
                nsl[i] = -1;
            } else {
                nsl[i] = st.peek();
            }
            st.push(i);
        }

        return nsl;
    }

    private int[] NSR(int[] arr) {
        Stack<Integer> st = new Stack<>();
        int len = arr.length;
        int nsr[] = new int[len];
        nsr[len - 1] = len;
        st.push(len - 1);

        for (int i = len - 2; i >= 0; i--) {
            while (!st.isEmpty() && arr[st.peek()] > arr[i]) {
                st.pop();
            }

            if (st.isEmpty()) {
                nsr[i] = len;
            } else {
                nsr[i] = st.peek();
            }
            st.push(i);
        }

        return nsr;
    }

    public int sumSubarrayMins(int[] arr) {
        int nsl[] = NSL(arr);
        int nsr[] = NSR(arr);
        long ans = 0;
        int MOD = 1000000007;

        for (int i = 0; i < arr.length; i++) {
            long left = i - nsl[i];
            long right = nsr[i] - i;
            long totalWays = left * right;
            long minCount = totalWays * arr[i];
            ans = (ans + minCount) % MOD;
        }

        return (int) ans;
    }
}