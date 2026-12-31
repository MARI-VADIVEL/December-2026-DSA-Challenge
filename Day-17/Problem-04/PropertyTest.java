import java.util.*;

class PropertyTest {
    static void check(boolean ok) {
        if (!ok) throw new AssertionError("disconnected cycle parity");
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        for (int n=3; n<=80; n++) {
            int[][] g=new int[n+1][];
            g[0]=new int[0];
            for (int i=1; i<=n; i++) g[i]=new int[]{i==1?n:i-1,i==n?1:i+1};
            check(s.isBipartite(g)==(n%2==0));
        }
    }
}
