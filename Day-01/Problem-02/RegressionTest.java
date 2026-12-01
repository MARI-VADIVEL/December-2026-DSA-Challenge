import java.util.*;

class RegressionTest {
    static void check(boolean condition) {
        if (!condition) throw new AssertionError();
    }

    public static void main(String[] args) {
        Solution solution = new Solution();
        check(solution.findMaxK(new int[]{-8, 3, 8, -3}) == 8);
        check(solution.findMaxK(new int[]{1, 1}) == -1);
        check(solution.findMaxK(new int[]{7, -7}) == 7);
        // Both sign extremes
        check(solution.findMaxK(new int[]{1000, -1, 1, -1000}) == 1000);
    }
}
