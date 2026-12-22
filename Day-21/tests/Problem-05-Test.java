class Main {
    private static void check(int actual, int expected) {
        if (actual != expected) throw new AssertionError(actual + " != " + expected);
    }

    public static void main(String[] args) {
        Solution solution = new Solution();
        check(solution.scheduleCourse(new int[][]{
            {100, 200}, {200, 1300}, {1000, 1250}, {2000, 3200}
        }), 3);
        check(solution.scheduleCourse(new int[][]{{1, 2}}), 1);
        check(solution.scheduleCourse(new int[][]{{3, 2}, {4, 3}}), 0);
        check(solution.scheduleCourse(new int[][]{{5, 5}, {4, 6}, {2, 6}}), 2);
    }
}
