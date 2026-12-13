class EdgeTests {
    public static void main(String[] args) {
        Solution s = new Solution();
        if (!(s.myPow(2,-3) == 0.125)) throw new AssertionError("Case 1");
        if (!(s.myPow(-2,3) == -8)) throw new AssertionError("Case 2");
        if (!(s.myPow(0,4) == 0)) throw new AssertionError("Case 3");
        if (!(s.myPow(7,0) == 1)) throw new AssertionError("Case 4");
    }
}
