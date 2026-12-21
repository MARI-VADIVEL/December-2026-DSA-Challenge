import java.util.ArrayDeque;
import java.util.Arrays;

class Solution {
    private record Visit(int row, int col, int cost) {}
    private static final int[] STEP = {-1, 0, 1, 0, -1};

    public int minimumObstacles(int[][] grid) {
        int rows = grid.length;
        int cols = grid[0].length;
        int[][] cost = new int[rows][cols];
        for (int[] row : cost) Arrays.fill(row, Integer.MAX_VALUE);
        ArrayDeque<Visit> deque = new ArrayDeque<>();
        deque.add(new Visit(0, 0, 0));
        cost[0][0] = 0;
        while (!deque.isEmpty()) {
            Visit current = deque.removeFirst();
            if (current.cost != cost[current.row][current.col]) continue;
            if (current.row == rows - 1 && current.col == cols - 1) return current.cost;
            for (int d = 0; d < 4; d++) {
                int r = current.row + STEP[d];
                int c = current.col + STEP[d + 1];
                if (r < 0 || r >= rows || c < 0 || c >= cols) continue;
                int next = current.cost + grid[r][c];
                if (next >= cost[r][c]) continue;
                cost[r][c] = next;
                Visit visit = new Visit(r, c, next);
                if (grid[r][c] == 0) deque.addFirst(visit);
                else deque.addLast(visit);
            }
        }
        throw new IllegalArgumentException("Expected a nonempty rectangular grid");
    }
}
