import java.util.*;

class EdgeTests {
    public static void main(String[] args) {
        Solution s = new Solution();
        if (!(s.shortestPathLength(new int[][]{{}}) == 0)) throw new AssertionError();
        if (!(s.shortestPathLength(new int[][]{{1,2,3},{0},{0},{0}}) == 4)) throw new AssertionError();
    }
}
