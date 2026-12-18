import java.util.*;

class CrossCheck {
    public static void main(String[] args) {
        Solution s = new Solution();
        for (int height = 1; height <= 12; height++) {
            for (int width = 1; width <= 12; width++) {
                int[][] grid = new int[height][width];
                for (int[] row : grid) Arrays.fill(row, 1);
                if (s.islandPerimeter(grid) != 2 * (height + width)) throw new AssertionError();
                if (height > 1 && width > 1) {
                    grid[0][0] = 0;
                    if (s.islandPerimeter(grid) != 2 * (height + width)) throw new AssertionError();
                }
            }
        }
    }
}
