class EdgeTests {
    public static void main(String[] args) {
        Solution s = new Solution();
        if (!(s.numSubmatrixSumTarget(new int[][]{{1,-1},{0,1}},0) == 3)) throw new AssertionError("Case 1");
        if (!(s.numSubmatrixSumTarget(new int[][]{{0,0,0}},0) == 6)) throw new AssertionError("Case 2");
        if (!(s.numSubmatrixSumTarget(new int[][]{{1},{-1},{1}},1) == 3)) throw new AssertionError("Case 3");
        if (!(s.numSubmatrixSumTarget(new int[][]{{2}},3) == 0)) throw new AssertionError("Case 4");
    }
}
