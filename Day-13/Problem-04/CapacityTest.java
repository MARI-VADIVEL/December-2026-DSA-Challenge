import java.util.*;

class CapacityTest {
    public static void main(String[] args) {
        Solution s = new Solution();
        int[][] grid = new int[15][15];
        Arrays.fill(grid[0], 100);
        grid[1][14] = 100;
        Arrays.fill(grid[2], 6, 15, 100);
        for (int run = 0; run < 2; run++) {
            if (s.getMaximumGold(grid) != 2500) throw new AssertionError("Winding corridor");
        }
    }

}
