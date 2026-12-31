import java.util.*;

class PropertyTest {
    static void check(boolean ok) {
        if (!ok) throw new AssertionError("star graph revisit costs");
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        for (int n=3; n<=12; n++) {
            int[][] g=new int[n][];
            g[0]=new int[n-1];
            for (int i=1; i<n; i++) {
                g[0][i-1]=i;
                g[i]=new int[]{0};
            }
            check(s.shortestPathLength(g)==2*(n-2));
        }
    }
}
