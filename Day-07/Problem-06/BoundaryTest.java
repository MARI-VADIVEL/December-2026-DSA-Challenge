import java.util.*;

class BoundaryTest {
    static void check(boolean ok) {
        if (!ok) throw new AssertionError("interval intersections");
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        int[][] a = new int[1000][2], b = new int[1000][2];
        for (int i=0; i<1000; i++) {
            a[i] = new int[]{2*i,2*i+1};
            b[i] = new int[]{2*i+1,2*i+2};
        }
        int[][] out = s.intervalIntersection(a,b);
        check(out.length == 1999);
        for (int i=0; i<out.length; i++) check(Arrays.equals(out[i],new int[]{i+1,i+1}));
    }
}
