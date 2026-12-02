import java.util.*;

class CrossCheck {
    public static void main(String[] args) {
        Random random = new Random(2306);
        Solution solution = new Solution();
        for (int trial = 0; trial < 200; trial++) {
            List<String> pool = new ArrayList<>(List.of("a","b","c","ax","ay","bx","by","cx","cy"));
            Collections.shuffle(pool, random);
            String[] ideas = pool.subList(0, 2 + random.nextInt(pool.size() - 1)).toArray(String[]::new);
            RegressionTest.check(new Baseline().distinctNames(ideas) == solution.distinctNames(ideas));
        }
    }
}
