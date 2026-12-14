class EdgeTests {
    public static void main(String[] args) {
        Solution s = new Solution();
        int[] expected = {1,0,0,2,10};
        for (int n = 1; n <= expected.length; n++) {
            if (s.totalNQueens(n) != expected[n - 1]) throw new AssertionError(n);
        }
    }

}
