import java.util.*;

class CrossCheck {
    public static void main(String[] args) {
        Random random = new Random(2364);
        Solution solution = new Solution();
        for (int trial = 0; trial < 200; trial++) {
            int[] values = random.ints(1 + random.nextInt(24), 1, 21).toArray();
            RegressionTest.check(new Baseline().countBadPairs(values) == solution.countBadPairs(values));
        }
    }
}
