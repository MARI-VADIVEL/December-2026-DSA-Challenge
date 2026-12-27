import java.util.*;

class BoundaryTest {
    private static void check(boolean ok) {
        if (!ok) throw new AssertionError("split sums: "+ "BoundaryTest failed");
    }
    public static void main(String[] args) {
        Solution s = new Solution();
        int[] a=new int[100000];Arrays.fill(a,-100000);check(s.waysToSplitArray(a)==50000);Arrays.fill(a,0);check(s.waysToSplitArray(a)==99999);Arrays.fill(a,0,50000,100000);Arrays.fill(a,50000,100000,-100000);check(s.waysToSplitArray(a)==99999);
    }
}
