import java.util.*;

class CapacityTest {
    public static void main(String[] args) {
        Solution s = new Solution();
        int[][] grid = new int[1][100000];
        Arrays.fill(grid[0], 1, 99999, 1);
        if (s.minimumObstacles(grid) != 99998) throw new AssertionError();
    }
}
