import java.util.ArrayDeque;

class Solution {
    public int shortestPathBinaryMatrix(int[][] grid) {
        int n = grid.length;
        if (grid[0][0] != 0 || grid[n - 1][n - 1] != 0) return -1;
        ArrayDeque<Integer> queue = new ArrayDeque<>();
        queue.add(0);
        grid[0][0] = 1;
        for (int length = 1; !queue.isEmpty(); length++) {
            int layer = queue.size();
            for (int i = 0; i < layer; i++) {
                int cell = queue.remove();
                if (cell == n * n - 1) return length;
                for (int dr = -1; dr <= 1; dr++) {
                    for (int dc = -1; dc <= 1; dc++) {
                        int r = cell / n + dr;
                        int c = cell % n + dc;
                        if (r < 0 || c < 0 || r >= n || c >= n || grid[r][c] != 0) continue;
                        grid[r][c] = 1;
                        queue.add(r * n + c);
                    }
                }
            }
        }
        return -1;
    }
}
