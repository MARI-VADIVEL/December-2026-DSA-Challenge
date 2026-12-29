import java.util.*;

class PropertyTest {
    static void check(boolean ok) {
        if (!ok) throw new AssertionError("window maximum reflection");
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        Random r = new Random(20261229L);
        for (int t=0; t<50; t++) {
            int[] a=r.ints(30,-5,6).toArray(), b=new int[30];
            for (int i=0; i<30; i++) b[29-i]=a[i];
            for (int k=1; k<=30; k++) {
                int[] x=s.maxSlidingWindow(a,k), y=s.maxSlidingWindow(b,k);
                for (int i=0; i<x.length; i++) check(x[i]==y[30-k-i]);
            }
        }
    }
}
