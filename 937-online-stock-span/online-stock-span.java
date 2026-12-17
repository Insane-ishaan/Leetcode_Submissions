class StockSpanner {
    class Pair {
        int p;
        int d;

        public Pair(int p, int d) {
            this.p = p;
            this.d = d;
        }
    }

    Stack<Pair> st;

    public StockSpanner() {
        st = new Stack<>();
    }

    public int next(int price) {
        int span = 1;
        while (!st.isEmpty() && st.peek().p <= price) {
            span += st.peek().d;
            st.pop();
        }

        st.push(new Pair(price, span));
        return st.peek().d;
    }
}

/**
 * Your StockSpanner object will be instantiated and called as such:
 * StockSpanner obj = new StockSpanner();
 * int param_1 = obj.next(price);
 */