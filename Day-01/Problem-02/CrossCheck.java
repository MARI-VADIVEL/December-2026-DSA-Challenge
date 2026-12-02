import java.util.*;

class CrossCheck {
    public static void main(String[] args) {
        Random random = new Random(2441);
        Solution solution = new Solution();
        for (int trial = 0; trial < 200; trial++) {
            int[] values = random.ints(1 + random.nextInt(16), 1, 12).toArray();
            for (int i = 0; i < values.length; i++) {
                if (random.nextBoolean()) values[i] = -values[i];
            }
            RegressionTest.check(new Baseline().findMaxK(values) == solution.findMaxK(values));
        }
    }
}
