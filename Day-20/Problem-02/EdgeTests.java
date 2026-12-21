import java.util.*;

class EdgeTests {
    public static void main(String[] args) {
        Solution s = new Solution();
        if (!(s.shortestPathBinaryMatrix(new int[][]{{0}})==1)) throw new AssertionError();
        if (!(s.shortestPathBinaryMatrix(new int[][]{{1}})==-1)) throw new AssertionError();
        if (!(s.shortestPathBinaryMatrix(new int[][]{{0,1},{1,0}})==2)) throw new AssertionError();
    }
}
