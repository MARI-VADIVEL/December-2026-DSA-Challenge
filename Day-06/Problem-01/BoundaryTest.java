import java.util.*;

class BoundaryTest {
    private static void check(boolean ok) {
        if (!ok) throw new AssertionError("sign counts: "+ "BoundaryTest failed");
    }
    public static void main(String[] args) {
        Solution s = new Solution();
        int[] a=new int[2000];check(s.maximumCount(a)==0);Arrays.fill(a,-2000);check(s.maximumCount(a)==2000);Arrays.fill(a,2000);check(s.maximumCount(a)==2000);Arrays.fill(a,0,1000,-2000);check(s.maximumCount(a)==1000);
    }
}
