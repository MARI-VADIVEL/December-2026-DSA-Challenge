class Solution {
    public int getMaximumGold(int[][] grid) {
        int best = 0;
        for (int row = 0; row < grid.length; row++) {
            for (int col = 0; col < grid[0].length; col++) {
                if (grid[row][col] > 0) best = Math.max(best, collect(grid, row, col));
            }
        }
        return best;
    }

    private int collect(int[][] grid, int row, int col) {
        if (row < 0 || row >= grid.length || col < 0 || col >= grid[0].length
                || grid[row][col] == 0) return 0;
        int gold = grid[row][col];
        grid[row][col] = 0;
        int vertical = Math.max(collect(grid, row - 1, col), collect(grid, row + 1, col));
        int horizontal = Math.max(collect(grid, row, col - 1), collect(grid, row, col + 1));
        grid[row][col] = gold;
        return gold + Math.max(vertical, horizontal);
    }
}
