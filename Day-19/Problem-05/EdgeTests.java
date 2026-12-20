import java.util.*;

class EdgeTests {
    public static void main(String[] args) {
        Solution s = new Solution();
        if (!(s.maxNumEdgesToRemove(3,new int[][]{{1,1,2},{2,1,2},{3,1,2},{3,2,3}})==2)) throw new AssertionError();
        if (!(s.maxNumEdgesToRemove(3,new int[][]{{1,1,2},{3,2,3}})==-1)) throw new AssertionError();
    }
}
