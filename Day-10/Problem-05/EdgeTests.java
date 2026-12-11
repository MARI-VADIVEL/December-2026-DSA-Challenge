class EdgeTests {
    public static void main(String[] args) {
        Solution s = new Solution();
        if (!(java.util.Arrays.equals(s.canSeePersonsCount(new int[]{8, 3, 6, 2, 9}), new int[]{3, 1, 2, 1, 0}))) throw new AssertionError("Input [8, 3, 6, 2, 9]");
        if (!(java.util.Arrays.equals(s.canSeePersonsCount(new int[]{3}), new int[]{0}))) throw new AssertionError("Input [3]");
        if (!(java.util.Arrays.equals(s.canSeePersonsCount(new int[]{4, 3, 2, 1}), new int[]{1, 1, 1, 0}))) throw new AssertionError("Input [4, 3, 2, 1]");
        if (!(java.util.Arrays.equals(s.canSeePersonsCount(new int[]{4, 1, 2, 3}), new int[]{3, 1, 1, 0}))) throw new AssertionError("Input [4, 1, 2, 3]");
    }
}
