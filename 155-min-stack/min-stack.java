class MinStack {
    Stack<Integer> st;
    int min;

    public MinStack() {
        st = new Stack<>();
        min = Integer.MAX_VALUE;
    }

    public void push(int value) {
        st.push(value);
        min = Math.min(min, value);
    }

    public void pop() {
        int v = st.pop();
        if (v == min) {
            min = Integer.MAX_VALUE;
        }

        int arr[] = new int[st.size()];
        int i = 0;
        while (!st.isEmpty()) {
            arr[i++] = st.pop();
        }

        for (i = arr.length - 1; i >= 0; i--) {
            st.push(arr[i]);
            min = Math.min(min, arr[i]);
        }
    }

    public int top() {
        return st.peek();
    }

    public int getMin() {
        return min;
    }
}

/**
 * Your MinStack object will be instantiated and called as such:
 * MinStack obj = new MinStack();
 * obj.push(value);
 * obj.pop();
 * int param_3 = obj.top();
 * int param_4 = obj.getMin();
 */