import java.util.*;

class BoundaryTest {
    static void check(boolean ok) {
        if (!ok) throw new AssertionError("interval insertion");
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        int[][] a = new int[10000][2];
        for (int i = 0; i < a.length; i++) a[i] = new int[]{3*i,3*i+1};
        check(Arrays.deepEquals(s.insert(a,new int[]{1,29997}), new int[][]{{0,29998}}));
        check(Arrays.deepEquals(s.insert(new int[0][],new int[]{0,0}), new int[][]{{0,0}}));
    }
}
