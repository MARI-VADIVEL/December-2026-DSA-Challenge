class EdgeTests {
    public static void main(String[] args) {
        Solution s = new Solution();
        if (!(s.sumSubarrayMins(new int[]{2, 2, 1}) == 9)) throw new AssertionError("Input [2, 2, 1]");
        if (!(s.sumSubarrayMins(new int[]{3}) == 3)) throw new AssertionError("Input [3]");
        if (!(s.sumSubarrayMins(new int[]{2, 2, 2}) == 12)) throw new AssertionError("Input [2, 2, 2]");
        if (!(s.sumSubarrayMins(new int[]{3, 1, 2, 4}) == 17)) throw new AssertionError("Input [3, 1, 2, 4]");
    }
}
