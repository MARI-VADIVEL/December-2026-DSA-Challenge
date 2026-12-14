class CrossCheck {
    public static void main(String[] args) {
        Solution s = new Solution();
        for (int n = 1; n <= 9; n++) {
            if (s.totalNQueens(n) != place(new int[n], 0)) throw new AssertionError(n);
        }
    }
    private static int place(int[] cols, int row) {
        if (row == cols.length) return 1;
        int count = 0;
        for (int col = 0; col < cols.length; col++) {
            boolean safe = true;
            for (int r = 0; r < row; r++) {
                int delta = Math.abs(cols[r] - col);
                if (delta == 0 || delta == row - r) safe = false;
            }
            if (safe) {
                cols[row] = col;
                count += place(cols, row + 1);
            }
        }
        return count;
    }
}
