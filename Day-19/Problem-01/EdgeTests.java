import java.util.*;

class EdgeTests {
    public static void main(String[] args) {
        Solution s = new Solution();
        if (!(s.validPath(1,new int[0][],0,0))) throw new AssertionError();
        if (!(!s.validPath(4,new int[][]{{0,1},{1,2}},0,3))) throw new AssertionError();
    }
}
