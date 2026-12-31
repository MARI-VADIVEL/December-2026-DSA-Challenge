import java.util.*;

class PropertyTest {
    static void check(boolean ok) {
        if (!ok) throw new AssertionError("province bridge counts");
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        for (int n=3; n<=25; n++) {
            int[][] a=new int[n][n];
            for (int i=0; i<n; i++) a[i][i]=1;
            for (int i=1; i<n; i++) {
                a[i-1][i]=a[i][i-1]=1;
                check(s.findCircleNum(a)==n-i);
            }
            a[0][n-1]=a[n-1][0]=1;
            check(s.findCircleNum(a)==1);
        }
    }
}
