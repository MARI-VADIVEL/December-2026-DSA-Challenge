class EdgeTests {
    public static void main(String[] args) {
        Solution s = new Solution();
        if (!(s.eraseOverlapIntervals(new int[][]{{1,5},{1,2},{2,4},{4,6}})==1)) throw new AssertionError("Case 1");
        if (!(s.eraseOverlapIntervals(new int[][]{{-4,-2},{-2,0}})==0)) throw new AssertionError("Case 2");
        if (!(s.eraseOverlapIntervals(new int[][]{{1,2},{1,2},{1,2}})==2)) throw new AssertionError("Case 3");
    }
}
