class EdgeTests {
    public static void main(String[] args) {
        Solution s = new Solution();
        if (!(s.lastRemaining(1) == 1)) throw new AssertionError("Case 1");
        if (!(s.lastRemaining(2) == 2)) throw new AssertionError("Case 2");
        if (!(s.lastRemaining(6) == 4)) throw new AssertionError("Case 3");
        if (!(s.lastRemaining(9) == 6)) throw new AssertionError("Case 4");
    }
}
