import java.util.*;

class PropertyTest {
    static void check(boolean ok) {
        if (!ok) throw new AssertionError("bounded window scaling");
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        Random r = new Random(20261229L);
        for (int t=0; t<200; t++) {
            int[] a=r.ints(50,1,51).toArray();
            int[] b=Arrays.stream(a).map(x->3*x).toArray();
            int limit=r.nextInt(50);
            int best=s.longestSubarray(a,limit);
            check(best==s.longestSubarray(b,3*limit));
            check(best<=s.longestSubarray(a,limit+1));
        }
    }
}
