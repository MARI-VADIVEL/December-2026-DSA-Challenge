import java.util.*;

class RegressionTest {
    static void check(boolean condition) {
        if (!condition) throw new AssertionError();
    }

    public static void main(String[] args) {
        Solution solution = new Solution();
        check(solution.countBadPairs(new int[]{2, 3, 2, 5}) == 3);
        check(solution.countBadPairs(new int[]{1, 2, 3}) == 0);
        check(solution.countBadPairs(new int[]{1, 1, 1, 1}) == 6);
        // Count exceeds Integer.MAX_VALUE
        int[] equal = new int[100000];
        Arrays.fill(equal, 1);
        check(solution.countBadPairs(equal) == 4999950000L);
    }
}
