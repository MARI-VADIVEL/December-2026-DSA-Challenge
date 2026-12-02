import java.util.*;

class CrossCheck {
    public static void main(String[] args) {
        Random random = new Random(3160);
        Solution solution = new Solution();
        for (int trial = 0; trial < 200; trial++) {
            int[][] queries = new int[1 + random.nextInt(24)][2];
            for (int[] query : queries) {
                query[0] = random.nextInt(6);
                query[1] = 1 + random.nextInt(5);
            }
            RegressionTest.check(Arrays.equals(new Baseline().queryResults(5, queries), solution.queryResults(5, queries)));
        }
    }
}
