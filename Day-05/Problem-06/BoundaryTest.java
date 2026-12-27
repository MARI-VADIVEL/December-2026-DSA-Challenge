import java.util.*;

class BoundaryTest {
    private static void check(boolean ok) {
        if (!ok) throw new AssertionError("divisible ranges: "+ "BoundaryTest failed");
    }
    public static void main(String[] args) {
        Solution s = new Solution();
        int[] a=new int[30000];check(s.subarraysDivByK(a,10000)==450015000);Arrays.fill(a,-10000);check(s.subarraysDivByK(a,10000)==450015000);Arrays.fill(a,1);check(s.subarraysDivByK(a,10000)==30003);
    }
}
