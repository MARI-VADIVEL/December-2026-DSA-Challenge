class EdgeTests {
    public static void main(String[] args) {
        Solution s = new Solution();
        if (!(s.searchMatrix(new int[][]{{1,4,8},{12,16,20}},12))) throw new AssertionError("Case 1");
        if (!(!s.searchMatrix(new int[][]{{1,4,8},{12,16,20}},10))) throw new AssertionError("Case 2");
        if (!(s.searchMatrix(new int[][]{{-5},{2},{9}},9))) throw new AssertionError("Case 3");
        if (!(!s.searchMatrix(new int[][]{{3}},2))) throw new AssertionError("Case 4");
    }
}
