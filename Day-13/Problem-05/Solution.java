class Solution {
    public int totalNQueens(int n) {
        return place((1 << n) - 1, 0, 0, 0);
    }

    private int place(int board, int columns, int left, int right) {
        if (columns == board) return 1;
        int choices = board & ~(columns | left | right);
        int total = 0;
        while (choices != 0) {
            int queen = choices & -choices;
            choices ^= queen;
            total += place(board, columns | queen,
                    ((left | queen) << 1) & board, (right | queen) >>> 1);
        }
        return total;
    }
}
