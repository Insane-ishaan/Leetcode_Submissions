class Solution {
    private boolean isValid(int rowIdx, int colIdx, char ch, char[][] board) {
        for (int i = 0; i < 9; i++) {
            if (board[i][colIdx] == ch || board[rowIdx][i] == ch) {
                return false;
            }
        }

        int boxRowBd = (rowIdx / 3) * 3;
        int boxColBd = (colIdx / 3) * 3;
        for (int i = boxRowBd; i < boxRowBd + 3; i++) {
            for (int j = boxColBd; j < boxColBd + 3; j++) {
                if (board[i][j] == ch) {
                    return false;
                }
            }
        }

        return true;
    }

    private boolean helper(int rowIdx, int colIdx, char[][] board) {
        if (rowIdx == 9) {
            return true;
        }

        int nextRow = rowIdx;
        int nextCol = colIdx + 1;

        if (nextCol == 9) {
            nextRow++;
            nextCol = 0;
        }

        if (board[rowIdx][colIdx] == '.') {
            for (char ch = '1'; ch <= '9'; ch++) {
                if (isValid(rowIdx, colIdx, ch, board)) {
                    board[rowIdx][colIdx] = ch;

                    if (helper(nextRow, nextCol, board)) {
                        return true;
                    }

                    board[rowIdx][colIdx] = '.';
                }
            }
            return false;
        } else {
            return helper(nextRow, nextCol, board);
        }
    }

    public void solveSudoku(char[][] board) {
        helper(0, 0, board);
    }
}
