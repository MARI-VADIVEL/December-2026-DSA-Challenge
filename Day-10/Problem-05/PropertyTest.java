import java.util.*;

class PropertyTest {
    static void check(boolean ok) {
        if (!ok) throw new AssertionError("queue visibility");
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        Random r = new Random(20261229L);
        for (int t=0; t<80; t++) {
            int[] a=r.ints(1,1000).distinct().limit(40).toArray();
            int[] b=Arrays.copyOf(a,41);
            b[40]=1000;
            int[] x=s.canSeePersonsCount(a), y=s.canSeePersonsCount(b);
            int tallest=0;
            for (int i=39; i>=0; i--) {
                check(y[i]==x[i]+(a[i]>tallest?1:0));
                tallest=Math.max(tallest,a[i]);
            }
        }
    }
}
