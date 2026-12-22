class Main {
    private static void check(boolean actual, boolean expected) {
        if (actual != expected) throw new AssertionError(actual + " != " + expected);
    }

    public static void main(String[] args) {
        Solution solution = new Solution();
        check(solution.lemonadeChange(new int[]{5, 5, 5, 10, 20}), true);
        check(solution.lemonadeChange(new int[]{5, 5, 10, 10, 20}), false);
        check(solution.lemonadeChange(new int[]{5}), true);
        check(solution.lemonadeChange(new int[]{10}), false);
    }
}
