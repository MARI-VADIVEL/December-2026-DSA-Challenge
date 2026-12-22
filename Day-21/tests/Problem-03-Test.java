class Main {
    private static void check(int actual, int expected) {
        if (actual != expected) throw new AssertionError(actual + " != " + expected);
    }

    public static void main(String[] args) {
        Solution solution = new Solution();
        check(solution.jump(new int[]{2, 3, 1, 1, 4}), 2);
        check(solution.jump(new int[]{2, 3, 0, 1, 4}), 2);
        check(solution.jump(new int[]{0}), 0);
        check(solution.jump(new int[]{1, 1, 1, 1}), 3);
    }
}
