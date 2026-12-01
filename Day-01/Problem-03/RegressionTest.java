import java.util.*;

class RegressionTest {
    static void check(boolean condition) {
        if (!condition) throw new AssertionError();
    }

    static List<Integer> sorted(List<Integer> values) {
        List<Integer> copy = new ArrayList<>(values);
        Collections.sort(copy);
        return copy;
    }

    public static void main(String[] args) {
        Solution solution = new Solution();
        check(sorted(solution.findLonely(new int[]{4, 7, 7, 9, 10, 0})).equals(List.of(0, 4)));
        check(sorted(solution.findLonely(new int[]{2, 2, 3})).equals(List.of()));
        check(sorted(solution.findLonely(new int[]{0})).equals(List.of(0)));
        // Neighbors at the upper bound
        check(new HashSet<>(solution.findLonely(new int[]{1000000, 999999, 0})).equals(Set.of(0)));
    }
}
