import java.util.*;

class RegressionTest {
    static void check(boolean condition) {
        if (!condition) throw new AssertionError();
    }

    public static void main(String[] args) {
        Solution solution = new Solution();
        check(solution.distinctNames(new String[]{"ax", "ay", "by", "bz"}) == 2);
        check(solution.distinctNames(new String[]{"a", "b"}) == 0);
        check(solution.distinctNames(new String[]{"ax", "by", "cz"}) == 6);
        // Shared empty suffix
        check(solution.distinctNames(new String[]{"a", "b", "ax", "bz"}) == 2L);
    }
}
