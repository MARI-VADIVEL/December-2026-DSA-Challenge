class EdgeTests {
    public static void main(String[] args) {
        Solution s = new Solution();
        if (!(s.maxWidthRamp(new int[]{8, 3, 6, 2, 4}) == 3)) throw new AssertionError("Input [8, 3, 6, 2, 4]");
        if (!(s.maxWidthRamp(new int[]{3, 2, 1}) == 0)) throw new AssertionError("Input [3, 2, 1]");
        if (!(s.maxWidthRamp(new int[]{4, 4, 4}) == 2)) throw new AssertionError("Input [4, 4, 4]");
    }
}
