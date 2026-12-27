import java.util.*;

class BoundaryTest {
    private static void check(boolean ok) {
        if (!ok) throw new AssertionError("shipping capacity: "+ "BoundaryTest failed");
    }
    public static void main(String[] args) {
        Solution s = new Solution();
        int[] a=new int[50000];Arrays.fill(a,500);check(s.shipWithinDays(a,1)==25000000);check(s.shipWithinDays(a,50000)==500);check(s.shipWithinDays(a,49999)==1000);
    }
}
