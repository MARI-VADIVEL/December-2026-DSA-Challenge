class EdgeTests {
    public static void main(String[] args) {
        Solution s = new Solution();
        if (!(java.util.Arrays.equals(s.mostCompetitive(new int[]{5, 2, 4, 1, 3}, 3), new int[]{2, 1, 3}))) throw new AssertionError("Input ([5, 2, 4, 1, 3], 3)");
        if (!(java.util.Arrays.equals(s.mostCompetitive(new int[]{4, 2, 1}, 3), new int[]{4, 2, 1}))) throw new AssertionError("Input ([4, 2, 1], 3)");
        if (!(java.util.Arrays.equals(s.mostCompetitive(new int[]{3, 2, 1}, 1), new int[]{1}))) throw new AssertionError("Input ([3, 2, 1], 1)");
        if (!(java.util.Arrays.equals(s.mostCompetitive(new int[]{1, 1, 2}, 2), new int[]{1, 1}))) throw new AssertionError("Input ([1, 1, 2], 2)");
    }
}
