import java.util.*;

class BoundaryTest {
    static void check(boolean ok) {
        if (!ok) throw new AssertionError("shortest covering interval");
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        int[] q = new int[100000];
        Arrays.fill(q,10000000);
        q[1] = 1;
        q[2] = 9999999;
        int[] out = s.minInterval(new int[][]{{1,10000000},{10000000,10000000}},q);
        for (int i=0; i<q.length; i++) check(out[i] == (i==1 || i==2 ? 10000000 : 1));
    }
}
