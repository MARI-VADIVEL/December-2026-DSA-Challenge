import java.util.*;

class CapacityTest {
    public static void main(String[] args) {
        Solution s = new Solution();
        int n = 200000;
        int[][] edges = new int[n-1][2];
        for (int i = 1; i < n; i++) edges[i-1] = new int[]{i-1,i};
        if (!s.validPath(n,edges,0,n-1)) throw new AssertionError();
    }
}
