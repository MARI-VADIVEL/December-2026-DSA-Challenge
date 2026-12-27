import java.util.*;

class BoundaryTest {
    private static void check(boolean ok) {
        if (!ok) throw new AssertionError("binary balance: "+ "BoundaryTest failed");
    }
    public static void main(String[] args) {
        Solution s = new Solution();
        int[] a=new int[100000];check(s.findMaxLength(a)==0);Arrays.fill(a,50000,100000,1);check(s.findMaxLength(a)==100000);a[99999]=0;check(s.findMaxLength(a)==99998);
    }
}
