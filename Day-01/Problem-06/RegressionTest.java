import java.util.*;

class RegressionTest {
    static void check(boolean condition) {
        if (!condition) throw new AssertionError();
    }

    public static void main(String[] args) {
        Solution solution = new Solution();
        check(Arrays.equals(solution.queryResults(4, new int[][]{{1, 7}, {2, 7}, {1, 8}, {2, 8}}), new int[]{1, 1, 2, 1}));
        check(Arrays.equals(solution.queryResults(1, new int[][]{{0, 2}, {0, 2}}), new int[]{1, 1}));
        check(Arrays.equals(solution.queryResults(1000000000, new int[][]{{1000000000, 5}}), new int[]{1}));
        // A removed color returns
        check(Arrays.equals(solution.queryResults(2, new int[][]{{0, 4}, {0, 5}, {2, 4}}), new int[]{1, 1, 2}));
    }
}
