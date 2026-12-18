import java.util.*;

class EdgeTests {
    public static void main(String[] args) {
        Solution s = new Solution();
        if (!(s.isBipartite(new int[][]{{1,3},{0,2},{1,3},{0,2}}))) throw new AssertionError();
        if (!(!s.isBipartite(new int[][]{{},{2,3},{1,3},{1,2}}))) throw new AssertionError();
    }
}
