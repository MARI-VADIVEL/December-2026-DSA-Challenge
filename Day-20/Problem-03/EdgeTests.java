import java.util.*;

class EdgeTests {
    public static void main(String[] args) {
        Solution s = new Solution();
        if (!(s.orangesRotting(new int[][]{{2,1,1,1,2}})==2)) throw new AssertionError();
        if (!(s.orangesRotting(new int[][]{{2,0,1}})==-1)) throw new AssertionError();
        if (!(s.orangesRotting(new int[][]{{0}})==0)) throw new AssertionError();
    }
}
