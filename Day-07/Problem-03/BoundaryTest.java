import java.util.*;

class BoundaryTest {
    static void check(boolean ok) {
        if (!ok) throw new AssertionError("continuous interval union");
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        int[][] a = new int[10000][2];
        for (int i = 0; i < a.length; i++) a[i] = new int[]{9999-i, 10000-i};
        check(Arrays.deepEquals(s.merge(a), new int[][]{{0,10000}}));
        check(s.merge(new int[][]{{0,0},{1,1}}).length == 2);
    }
}
