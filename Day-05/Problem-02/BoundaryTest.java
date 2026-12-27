import java.util.*;

class BoundaryTest {
    private static void check(boolean ok) {
        if (!ok) throw new AssertionError("left-right sums: "+ "BoundaryTest failed");
    }
    public static void main(String[] args) {
        Solution s = new Solution();
        int[] a=new int[1000];Arrays.fill(a,100000);int[] b=s.leftRightDifference(a);for(int i=0;i<a.length;i++)check(b[i]==Math.abs(2*i-999)*100000);
    }
}
