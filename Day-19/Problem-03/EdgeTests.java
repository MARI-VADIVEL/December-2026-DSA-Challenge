import java.util.*;

class EdgeTests {
    public static void main(String[] args) {
        Solution s = new Solution();
        if (!(s.makeConnected(4,new int[][]{{0,1},{0,2},{1,2}})==1)) throw new AssertionError();
        if (!(s.makeConnected(4,new int[][]{{0,1},{1,2}})==-1)) throw new AssertionError();
    }
}
