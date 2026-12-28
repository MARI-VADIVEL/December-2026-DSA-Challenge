import java.util.*;

class BoundaryTest {
    static void check(boolean ok) {
        if (!ok) throw new AssertionError("minimum interval removals");
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        int[][] a = new int[100000][2];
        for (int i = 0; i < a.length; i++) a[i] = new int[]{i-50000,i-49999};
        check(s.eraseOverlapIntervals(a) == 0);
        for (int[] p : a) { p[0] = -50000; p[1] = 50000; }
        check(s.eraseOverlapIntervals(a) == 99999);
    }
}
