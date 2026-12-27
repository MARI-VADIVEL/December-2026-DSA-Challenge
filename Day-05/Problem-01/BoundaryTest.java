import java.util.*;

class BoundaryTest {
    private static void check(boolean ok) {
        if (!ok) throw new AssertionError("altitude: "+ "BoundaryTest failed");
    }
    public static void main(String[] args) {
        Solution s = new Solution();
        int[] a=new int[100];Arrays.fill(a,100);check(s.largestAltitude(a)==10000);Arrays.fill(a,-100);check(s.largestAltitude(a)==0);a[0]=100;check(s.largestAltitude(a)==100);
    }
}
