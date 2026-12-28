import java.util.*;

class CrossCheck {
    static void check(boolean ok) {
        if (!ok) throw new AssertionError("interval insertion");
    }

    // Double coordinates so an uncovered half-step separates adjacent intervals.
    static int[][] union(int[][] input) {
        boolean[] covered = new boolean[100];
        for (int[] p : input) Arrays.fill(covered, 2*p[0], 2*p[1]+1, true);
        List<int[]> runs = new ArrayList<>();
        for (int i=0; i<covered.length; i++) if (covered[i]) {
            int start = i;
            while (covered[i+1]) i++;
            runs.add(new int[]{start/2,i/2});
        }
        return runs.toArray(int[][]::new);
    }
    public static void main(String[] args) {
        Solution s = new Solution();
        Random r = new Random(20261228L);
        for (int trial=0; trial<300; trial++) {
            int[][] a = new int[6][2];
            for (int i = 0; i < 6; i++) a[i] = new int[]{4*i,4*i+2};
            int start = r.nextInt(26);
            int[] extra = {start, start+r.nextInt(15)};
            int[][] all = Arrays.copyOf(a,7);
            all[6] = extra;
            int[][] expected = union(all);
            check(Arrays.deepEquals(expected, s.insert(a,extra)));
        }
    }
}
