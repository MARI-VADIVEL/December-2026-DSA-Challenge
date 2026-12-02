import java.util.*;

class CrossCheck {
    public static void main(String[] args) {
        Random random = new Random(2150);
        Solution solution = new Solution();
        for (int trial = 0; trial < 200; trial++) {
            int[] values = random.ints(1 + random.nextInt(20), 0, 30).toArray();
            List<Integer> expected = new Baseline().findLonely(values);
            RegressionTest.check(expected.equals(RegressionTest.sorted(solution.findLonely(values))));
        }
    }
}
