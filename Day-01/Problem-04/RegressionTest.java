import java.util.*;

class RegressionTest {
    static void check(boolean condition) {
        if (!condition) throw new AssertionError();
    }

    static void validate(int[] sizes, List<List<Integer>> groups) {
        Set<Integer> seen = new HashSet<>();
        for (List<Integer> group : groups) {
            check(!group.isEmpty());
            for (int person : group) {
                check(person >= 0 && person < sizes.length);
                check(seen.add(person) && sizes[person] == group.size());
            }
        }
        check(seen.size() == sizes.length);
    }

    public static void main(String[] args) {
        Solution solution = new Solution();
        validate(new int[]{2, 1, 2, 2, 2}, solution.groupThePeople(new int[]{2, 1, 2, 2, 2}));
        validate(new int[]{1}, solution.groupThePeople(new int[]{1}));
        validate(new int[]{3, 3, 3}, solution.groupThePeople(new int[]{3, 3, 3}));
        // Every ID appears exactly once
        int[] sizes = {2, 3, 2, 3, 1, 3};
        validate(sizes, solution.groupThePeople(sizes));
    }
}
