class EdgeTests {
    public static void main(String[] args) {
        Solution s = new Solution();
        if (!(s.isPerfectSquare(49))) throw new AssertionError("Case 1");
        if (!(s.isPerfectSquare(1))) throw new AssertionError("Case 2");
        if (!(!s.isPerfectSquare(2))) throw new AssertionError("Case 3");
        if (!(s.isPerfectSquare(2147395600))) throw new AssertionError("Case 4");
        if (!(!s.isPerfectSquare(Integer.MAX_VALUE))) throw new AssertionError("Case 5");
    }
}
