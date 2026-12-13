class EdgeTests {
    public static void main(String[] args) {
        Solution s = new Solution();
        if (!(s.subsetXORSum(new int[]{7}) == 7)) throw new AssertionError("Case 1");
        if (!(s.subsetXORSum(new int[]{2,3}) == 6)) throw new AssertionError("Case 2");
        if (!(s.subsetXORSum(new int[]{5,5}) == 10)) throw new AssertionError("Case 3");
        if (!(s.subsetXORSum(new int[]{1,2,4}) == 28)) throw new AssertionError("Case 4");
    }
}
