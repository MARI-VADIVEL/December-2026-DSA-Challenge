import java.util.*;

class CrossCheck {
    static void check(boolean ok) {
        if (!ok) throw new AssertionError("interval intersections");
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        Random r = new Random(20261228L);
        for (int trial=0; trial<300; trial++) {
            int[][] a = new int[7][2], b = new int[9][2];
            for (int i=0; i<7; i++) a[i] = new int[]{5*i,5*i+r.nextInt(5)};
            for (int i=0; i<9; i++) b[i] = new int[]{4*i,4*i+r.nextInt(4)};
            List<int[]> want = new ArrayList<>();
            for (int[] x : a) for (int[] y : b) {
                int l = Math.max(x[0],y[0]), h = Math.min(x[1],y[1]);
                if (l <= h) want.add(new int[]{l,h});
            }
            check(Arrays.deepEquals(want.toArray(),s.intervalIntersection(a,b)));
        }
    }
}
