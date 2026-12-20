import java.util.*;

class CapacityTest {
    public static void main(String[] args) {
        Solution s = new Solution();
        int n = 100000;
        int[][] edges = new int[n][3];
        edges[0] = new int[]{1,1,n};
        for (int i = 1; i < n; i++) edges[i] = new int[]{3,i,i+1};
        if (s.maxNumEdgesToRemove(n,edges) != 1) throw new AssertionError();
    }
}
