import java.util.ArrayDeque;

class Solution {
    private static final int[] STEP = {-1, 0, 1, 0, -1};

    public int orangesRotting(int[][] grid) {
        int cols = grid[0].length;
        ArrayDeque<Integer> queue = new ArrayDeque<>();
        int fresh = 0;
        for (int r = 0; r < grid.length; r++) {
            for (int c = 0; c < cols; c++) {
                if (grid[r][c] == 1) fresh++;
                if (grid[r][c] == 2) queue.add(r * cols + c);
            }
        }
        int minutes = 0;
        while (fresh > 0 && !queue.isEmpty()) {
            int layer = queue.size();
            minutes++;
            for (int i = 0; i < layer; i++) {
                int cell = queue.remove();
                for (int d = 0; d < 4; d++) {
                    int r = cell / cols + STEP[d];
                    int c = cell % cols + STEP[d + 1];
                    if (r < 0 || c < 0 || r >= grid.length || c >= cols || grid[r][c] != 1) continue;
                    grid[r][c] = 2;
                    fresh--;
                    queue.add(r * cols + c);
                }
            }
        }
        return fresh == 0 ? minutes : -1;
    }
}
