import java.util.*;

class CrossCheck {
    public static void main(String[] args) {
        Random random = new Random(2341);
        Solution solution = new Solution();
        for (int trial = 0; trial < 200; trial++) {
            int[] values = random.ints(1 + random.nextInt(20), 0, 8).toArray();
            int[] expected = new Baseline().numberOfPairs(values.clone());
            int[] actual = solution.numberOfPairs(values);
            RegressionTest.check(Arrays.equals(expected, actual));
        }
    }
}
