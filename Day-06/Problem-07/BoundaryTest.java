import java.util.*;

class BoundaryTest {
    private static void check(boolean ok) {
        if (!ok) throw new AssertionError("pair distances: "+ "BoundaryTest failed");
    }
    public static void main(String[] args) {
        Solution s = new Solution();
        int[] a=new int[10000];int pairs=a.length*(a.length-1)/2;check(s.smallestDistancePair(a.clone(),pairs)==0);Arrays.fill(a,5000,10000,1000000);int same=2*(5000*4999/2);check(s.smallestDistancePair(a.clone(),same)==0);check(s.smallestDistancePair(a.clone(),same+1)==1000000);check(s.smallestDistancePair(a.clone(),pairs)==1000000);
    }
}
