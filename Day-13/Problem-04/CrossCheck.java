class CrossCheck {
    public static void main(String[] args) {
        Solution s = new Solution();
        for (int mask = 0; mask < 64; mask++) {
            int[][] grid = new int[2][3];
            for (int i = 0; i < 6; i++) if ((mask & (1 << i)) != 0) grid[i/3][i%3] = i+1;
            int best = 0;
            for (int i = 0; i < 6; i++) best = Math.max(best, walk(grid, i, 0));
            if (s.getMaximumGold(grid) != best) throw new AssertionError(mask);
        }
    }
    private static int walk(int[][] grid, int at, int used) {
        int bit = 1 << at;
        int value = grid[at/3][at%3];
        if (value == 0 || (used & bit) != 0) return 0;
        int best = 0;
        for (int next = 0; next < 6; next++) {
            int distance = Math.abs(at/3 - next/3) + Math.abs(at%3 - next%3);
            if (distance == 1) best = Math.max(best, walk(grid, next, used | bit));
        }
        return value + best;
    }
}
