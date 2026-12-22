class Main {
    private static void check(boolean actual, boolean expected) {
        if (actual != expected) throw new AssertionError(actual + " != " + expected);
    }

    public static void main(String[] args) {
        Solution solution = new Solution();
        check(solution.canJump(new int[]{2, 3, 1, 1, 4}), true);
        check(solution.canJump(new int[]{3, 2, 1, 0, 4}), false);
        check(solution.canJump(new int[]{0}), true);
        check(solution.canJump(new int[]{2, 0, 0}), true);
    }
}
