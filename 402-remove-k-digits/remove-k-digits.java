class Solution {
    public String removeKdigits(String num, int k) {
        if (num.length() == k) {
            return "0";
        }

        Stack<Character> st = new Stack<>();

        for (char ch : num.toCharArray()) {
            while (!st.isEmpty() && k > 0 && ch < st.peek()) {
                st.pop();
                k--;
            }

            st.push(ch);
        }

        while (!st.isEmpty() && k > 0) {
            st.pop();
            k--;
        }

        StringBuilder str = new StringBuilder();
        while (!st.isEmpty()) {
            str.insert(0, st.pop());
        }

        while (str.length() > 0 && str.charAt(0) == '0') {
            str.deleteCharAt(0);
        }

        if(str.length() == 0){
            return "0";
        }

        return str.toString();
    }
}