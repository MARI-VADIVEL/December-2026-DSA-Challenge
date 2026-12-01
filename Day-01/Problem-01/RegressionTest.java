import java.util.*;

class RegressionTest {
    static void check(boolean condition) {
        if (!condition) throw new AssertionError();
    }

    public static void main(String[] args) {
        Solution solution = new Solution();
        check(Arrays.equals(solution.numberOfPairs(new int[]{4, 4, 4, 2, 2}), new int[]{2, 1}));
        check(Arrays.equals(solution.numberOfPairs(new int[]{0}), new int[]{0, 1}));
        check(Arrays.equals(solution.numberOfPairs(new int[]{100, 100, 100, 100}), new int[]{2, 0}));
        // 100 copies of 9
        int[] values = new int[100];
        Arrays.fill(values, 9);
        check(Arrays.equals(solution.numberOfPairs(values), new int[]{50, 0}));
    }
}
