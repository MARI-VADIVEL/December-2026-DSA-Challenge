import java.util.*;

class EdgeTests {
    public static void main(String[] args) {
        Solution s = new Solution();
        if (!(s.findCircleNum(new int[][]{{1}}) == 1)) throw new AssertionError();
        if (!(s.findCircleNum(new int[][]{{1,1,0},{1,1,0},{0,0,1}}) == 2)) throw new AssertionError();
    }
}
