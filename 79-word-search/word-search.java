class Solution {
    private int dir[][] = { { 0, 1 }, { 0, -1 }, { 1, 0 }, { -1, 0 } };

    private boolean isValid(int n, int m, int newR, int newC) {
        return newR >= 0 && newC >= 0 && newR < n && newC < m;
    }

    private boolean helper(char[][] board, int n, int m, int i, int j, int idx, String w) {
        if (idx >= w.length()) {
            return true;
        }

        if (board[i][j] == '$') {
            return false;
        }

        char wd = board[i][j];
        board[i][j] = '$';

        for (int d = 0; d < 4; d++) {
            int newR = i + dir[d][0];
            int newC = j + dir[d][1];

            if (isValid(n, m, newR, newC) && board[newR][newC] == w.charAt(idx)) {
                if (helper(board, n, m, newR, newC, idx + 1, w)) {
                    return true;
                }
            }
        }

        board[i][j] = wd;

        return false;
    }

    public boolean exist(char[][] board, String word) {
        int n = board.length;
        int m = board[0].length;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (word.charAt(0) == board[i][j]) {
                    if (helper(board, n, m, i, j, 1, word)) {
                        return true;
                    }
                }
            }
        }

        return false;
    }
}