import java.util.*;

class BoundaryTest {
    static void check(boolean ok) {
        if (!ok) throw new AssertionError("relative sorting by priority");
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        int[] a = new int[1000];
        Arrays.fill(a, 0, 499, 1000);
        a[999] = 1;
        int[] b = s.relativeSortArray(a, new int[]{1000, 0});
        for (int i = 0; i < 1000; i++)
            check(b[i] == (i < 499 ? 1000 : i < 999 ? 0 : 1));
    }
}
