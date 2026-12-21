import java.util.*;

class EdgeTests {
    public static void main(String[] args) {
        Solution s = new Solution();
        if (!(s.minimumObstacles(new int[][]{{0,1,0},{0,1,0},{0,0,0}})==0)) throw new AssertionError();
        if (!(s.minimumObstacles(new int[][]{{0,1,1,0}})==2)) throw new AssertionError();
    }
}
