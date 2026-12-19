import java.util.*;

class EdgeTests {
    public static void main(String[] args) {
        Solution s = new Solution();
        if (!(!s.canFinish(3,new int[][]{{1,0},{2,1},{1,2}}))) throw new AssertionError();
        if (!(s.canFinish(2,new int[0][]))) throw new AssertionError();
        if (!(!s.canFinish(1,new int[][]{{0,0}}))) throw new AssertionError();
    }
}
