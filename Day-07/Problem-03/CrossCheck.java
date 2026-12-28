import java.util.*;

class CrossCheck {
    static void check(boolean ok) {
        if (!ok) throw new AssertionError("continuous interval union");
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
            int[][] a = new int[8][2];
            for (int[] pair : a) {
                pair[0] = r.nextInt(15);
                pair[1] = pair[0] + r.nextInt(6);
            }
            int[][] expected = union(a);
            check(Arrays.deepEquals(expected, s.merge(a)));
        }
    }
}
