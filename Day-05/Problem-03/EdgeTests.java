class EdgeTests {
    public static void main(String[] args) {
        Solution s = new Solution();
        if (!(java.util.Arrays.equals(s.xorQueries(new int[]{2,7,3},new int[][]{{1,2},{0,0}}),new int[]{4,2}))) throw new AssertionError("Case 1");
        if (!(java.util.Arrays.equals(s.xorQueries(new int[]{5,5},new int[][]{{0,1},{1,1},{0,1}}),new int[]{0,5,0}))) throw new AssertionError("Case 2");
        if (!(s.xorQueries(new int[]{1000000000},new int[][]{{0,0}})[0] == 1000000000)) throw new AssertionError("Case 3");
    }
}
