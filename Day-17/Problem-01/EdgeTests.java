import java.util.*;

class EdgeTests {
    public static void main(String[] args) {
        Solution s = new Solution();
        if (!(s.islandPerimeter(new int[][]{{1}}) == 4)) throw new AssertionError();
        if (!(s.islandPerimeter(new int[][]{{1,1},{1,1}}) == 8)) throw new AssertionError();
        if (!(s.islandPerimeter(new int[][]{{1,1},{1,0}}) == 8)) throw new AssertionError();
    }
}
