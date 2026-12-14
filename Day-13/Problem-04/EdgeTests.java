import java.util.*;

class EdgeTests {
    public static void main(String[] args) {
        Solution s = new Solution();
        if (s.getMaximumGold(new int[][]{{0}}) != 0) throw new AssertionError("Empty mine");
        if (s.getMaximumGold(new int[][]{{7,0,9}}) != 9) throw new AssertionError("Separate islands");
        int[][] grid = {{0,6,0},{5,8,7},{0,9,0}};
        if (s.getMaximumGold(grid) != 24) throw new AssertionError("Branch");
        if (!Arrays.deepEquals(grid, new int[][]{{0,6,0},{5,8,7},{0,9,0}})) throw new AssertionError("Restore");
    }

}
