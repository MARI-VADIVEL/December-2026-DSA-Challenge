import java.util.*;

class PropertyTest {
    static void check(boolean ok) {
        if (!ok) throw new AssertionError("subarray minimum ownership");
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        Random r = new Random(20261229L);
        for (int n : new int[]{1,2,37,1000,30000}) {
            int[] a=r.ints(n,29990,30000).toArray();
            int[] b=Arrays.stream(a).map(x->x+1).toArray();
            check(s.sumSubarrayMins(b)==(s.sumSubarrayMins(a)+(long)n*(n+1)/2)%1000000007);
        }
    }
}
