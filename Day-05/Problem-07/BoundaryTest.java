import java.util.*;

class BoundaryTest {
    private static void check(boolean ok) {
        if (!ok) throw new AssertionError("matrix rectangles: "+ "BoundaryTest failed");
    }
    public static void main(String[] args) {
        Solution s = new Solution();
        int[][] a=new int[100][100];check(s.numSubmatrixSumTarget(a,0)==25502500);check(s.numSubmatrixSumTarget(new int[1][100],0)==5050);check(s.numSubmatrixSumTarget(new int[100][1],0)==5050);check(s.numSubmatrixSumTarget(a,100000000)==0);
    }
}
