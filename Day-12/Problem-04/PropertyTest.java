import java.util.*;

class PropertyTest {
    static void check(boolean ok) {
        if (!ok) throw new AssertionError("elimination symmetry");
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        for (int m=1; m<=5000; m++) {
            int expected=2*(m+1-s.lastRemaining(m));
            check(s.lastRemaining(2*m)==expected);
            check(s.lastRemaining(2*m+1)==expected);
        }
    }
}
