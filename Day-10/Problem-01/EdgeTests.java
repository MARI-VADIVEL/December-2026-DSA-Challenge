class EdgeTests {
    public static void main(String[] args) {
        Solution s = new Solution();
        if (!(java.util.Arrays.equals(s.finalPrices(new int[]{7, 4, 4, 6}), new int[]{3, 0, 4, 6}))) throw new AssertionError("Input [7, 4, 4, 6]");
        if (!(java.util.Arrays.equals(s.finalPrices(new int[]{3}), new int[]{3}))) throw new AssertionError("Input [3]");
        if (!(java.util.Arrays.equals(s.finalPrices(new int[]{2, 3, 4}), new int[]{2, 3, 4}))) throw new AssertionError("Input [2, 3, 4]");
        if (!(java.util.Arrays.equals(s.finalPrices(new int[]{5, 5}), new int[]{0, 5}))) throw new AssertionError("Input [5, 5]");
    }
}
