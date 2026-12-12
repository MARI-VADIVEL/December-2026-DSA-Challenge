class EdgeTests {
    static void check(boolean ok) {
        if (!ok) throw new AssertionError();
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        check(s.longestSubarray(new int[]{4,2,2,5}, 2) == 3);
        check(s.longestSubarray(new int[]{1,1,1}, 0) == 3);
        check(s.longestSubarray(new int[]{1,1000000000}, 0) == 1);
    }
}
