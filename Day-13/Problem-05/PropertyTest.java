import java.util.*;

class PropertyTest {
    static void check(boolean ok) {
        if (!ok) throw new AssertionError("queen reflection pairs");
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        int[] counts={0,1,0,0,2,10,4,40,92,352};
        for (int n=9; n>=1; n--) {
            int count=s.totalNQueens(n);
            check(count==counts[n]);
            if (n>1) check(count%2==0);
        }
    }
}
