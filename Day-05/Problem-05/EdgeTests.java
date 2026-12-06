class EdgeTests {
    public static void main(String[] args) {
        Solution s = new Solution();
        if (!(s.findMaxLength(new int[]{0,0,1,0,1}) == 4)) throw new AssertionError("Case 1");
        if (!(s.findMaxLength(new int[]{1,0}) == 2)) throw new AssertionError("Case 2");
        if (!(s.findMaxLength(new int[]{0,0,0}) == 0)) throw new AssertionError("Case 3");
        if (!(s.findMaxLength(new int[]{1,0,1,0,1,0}) == 6)) throw new AssertionError("Case 4");
    }
}
