import java.util.*;

class PropertyTest {
    static void check(boolean ok) {
        if (!ok) throw new AssertionError("subsequence rank preservation");
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        Random r = new Random(20261229L);
        for (int t=0; t<60; t++) {
            int[] a=r.ints(20,0,8).toArray();
            int[] b=Arrays.stream(a).map(x->3*x+1).toArray();
            for (int k=1; k<=20; k++)
                check(Arrays.equals(s.mostCompetitive(b,k),Arrays.stream(s.mostCompetitive(a,k)).map(x->3*x+1).toArray()));
        }
    }
}
