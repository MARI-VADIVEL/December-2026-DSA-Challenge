import java.util.*;

class BoundaryTest {
    private static void check(boolean ok) {
        if (!ok) throw new AssertionError("matrix lookup: "+ "BoundaryTest failed");
    }
    public static void main(String[] args) {
        Solution s = new Solution();
        int[][] a=new int[100][100];for(int i=0;i<100;i++)for(int j=0;j<100;j++)a[i][j]=-10000+2*(100*i+j);check(s.searchMatrix(a,-10000));check(s.searchMatrix(a,9998));check(!s.searchMatrix(a,9999));check(!s.searchMatrix(a,-9999));
    }
}
