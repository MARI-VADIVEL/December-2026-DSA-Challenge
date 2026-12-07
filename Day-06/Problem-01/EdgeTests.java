class EdgeTests {
    public static void main(String[] args) {
        Solution s = new Solution();
        if (!(s.maximumCount(new int[]{-4,-2,0,0,3}) == 2)) throw new AssertionError("Case 1");
        if (!(s.maximumCount(new int[]{0,0}) == 0)) throw new AssertionError("Case 2");
        if (!(s.maximumCount(new int[]{1,2}) == 2)) throw new AssertionError("Case 3");
        if (!(s.maximumCount(new int[]{-1}) == 1)) throw new AssertionError("Case 4");
    }
}
