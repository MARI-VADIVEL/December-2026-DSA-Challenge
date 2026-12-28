import java.util.*;

class CrossCheck {
    static void check(boolean ok) {
        if (!ok) throw new AssertionError("minimum interval removals");
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        Random r = new Random(20261228L);
        for (int trial=0; trial<300; trial++) {
            int[][] a = new int[8][2];
            for (int[] p : a) {
                p[0] = r.nextInt(16)-8;
                p[1] = p[0]+1+r.nextInt(6);
            }
            int best = 0;
            for (int mask = 1; mask < 256; mask++) {
                boolean ok = true;
                for (int i = 0; i < 8; i++) if ((mask & (1<<i)) != 0)
                    for (int j = 0; j < i; j++) if ((mask & (1<<j)) != 0)
                        ok &= a[i][1] <= a[j][0] || a[j][1] <= a[i][0];
                if (ok) best = Math.max(best, Integer.bitCount(mask));
            }
            check(s.eraseOverlapIntervals(a) == 8-best);
        }
    }
}
