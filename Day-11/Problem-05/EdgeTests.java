class EdgeTests {
    static void check(boolean ok) {
        if (!ok) throw new AssertionError();
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        check(java.util.Arrays.equals(s.maxSlidingWindow(new int[]{4,1,3,3,2},2), new int[]{4,3,3,3}));
        check(java.util.Arrays.equals(s.maxSlidingWindow(new int[]{-4,-2},2), new int[]{-2}));
        check(java.util.Arrays.equals(s.maxSlidingWindow(new int[]{9,1},1), new int[]{9,1}));
    }
}
