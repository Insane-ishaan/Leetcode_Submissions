class Solution {
    List<String> ans;
    private void helper(int n, int open, int close, StringBuilder str) {
        if (open > n || close > open) {
            return;
        }

        if (str.length() == 2 * n) {
            ans.add(new String(str));
            return;
        }

        helper(n, open + 1, close, str.append("("));
        str.deleteCharAt(str.length() - 1);
        helper(n, open, close + 1, str.append(")"));
        str.deleteCharAt(str.length() - 1);
    }

    public List<String> generateParenthesis(int n) {
        ans = new ArrayList<>();
        helper(n, 0, 0, new StringBuilder(""));
        return ans;
    }
}