import java.util.*;

class CrossCheck {
    static void check(boolean ok) {
        if (!ok) throw new AssertionError("shortest covering interval");
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        Random r = new Random(20261228L);
        for (int trial=0; trial<300; trial++) {
            int[][] a = new int[12][2];
            for (int[] p : a) {
                p[0] = 1+r.nextInt(20);
                p[1] = p[0]+r.nextInt(12);
            }
            int[] q = r.ints(20,1,35).toArray();
            int[] want = Arrays.stream(q).map(x -> Arrays.stream(a)
                .filter(p -> p[0]<=x && x<=p[1]).mapToInt(p -> p[1]-p[0]+1).min().orElse(-1)).toArray();
            check(Arrays.equals(want,s.minInterval(a,q)));
        }
    }
}
