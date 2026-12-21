class Solution {
    List<String> ans;

    private boolean isValid(String str) {
        Stack<Character> st = new Stack<>();

        for (char ch : str.toCharArray()) {
            if (!st.isEmpty() && st.peek() == '(' && ch == ')') {
                st.pop();
            } else {
                st.push(ch);
            }
        }
        if (st.isEmpty()) {
            return true;
        }
        return false;
    }

    private void helper(int n, StringBuilder str) {
        if (str.length() == 2 * n) {
            if (isValid(str.toString())) {
                ans.add(new String(str));
            }
            return;
        }

        str.append("(");
        helper(n, str);
        str.deleteCharAt(str.length() - 1);
        str.append(")");
        helper(n, str);
        str.deleteCharAt(str.length() - 1);
    }

    public List<String> generateParenthesis(int n) {
        ans = new ArrayList<>();
        helper(n, new StringBuilder(""));
        return ans;
    }
}