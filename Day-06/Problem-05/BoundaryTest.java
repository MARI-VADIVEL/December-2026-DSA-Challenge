import java.util.*;

class BoundaryTest {
    private static void check(boolean ok) {
        if (!ok) throw new AssertionError("divisor feasibility: "+ "BoundaryTest failed");
    }
    public static void main(String[] args) {
        Solution s = new Solution();
        int[] a=new int[50000];Arrays.fill(a,1000000);check(s.smallestDivisor(a,1000000)==50000);Arrays.fill(a,1);check(s.smallestDivisor(a,50000)==1);a[49999]=1000000;check(s.smallestDivisor(a,50000)==1000000);
    }
}
