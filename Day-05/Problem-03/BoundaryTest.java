import java.util.*;

class BoundaryTest {
    private static void check(boolean ok) {
        if (!ok) throw new AssertionError("range XOR: "+ "BoundaryTest failed");
    }
    public static void main(String[] args) {
        Solution s = new Solution();
        int n=30000;int[] a=new int[n];Arrays.fill(a,1000000000);int[][] q=new int[n][2];for(int i=0;i<n;i++)q[i]=new int[]{0,i};int[] b=s.xorQueries(a,q);for(int i=0;i<n;i++)check(b[i]==(i%2==0?1000000000:0));
    }
}
