import java.util.*;

class PropertyTest {
    static void check(boolean ok) {
        if (!ok) throw new AssertionError("ramp reflection");
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        Random r = new Random(20261229L);
        for (int t=0; t<200; t++) {
            int[] a=r.ints(40,0,11).toArray(), b=new int[40];
            for (int i=0; i<40; i++) b[39-i]=10-a[i];
            check(s.maxWidthRamp(a)==s.maxWidthRamp(b));
        }
    }
}
