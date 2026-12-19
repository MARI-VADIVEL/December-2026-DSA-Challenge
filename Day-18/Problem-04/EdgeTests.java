import java.util.*;

class EdgeTests {
    public static void main(String[] args) {
        Solution s = new Solution();
        if (!(s.eventualSafeNodes(new int[][]{{1,2},{1},{}}).equals(List.of(2)))) throw new AssertionError();
        if (!(s.eventualSafeNodes(new int[][]{{1},{}}).equals(List.of(0,1)))) throw new AssertionError();
    }
}
