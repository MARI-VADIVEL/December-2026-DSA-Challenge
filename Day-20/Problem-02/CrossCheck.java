import java.util.*;

class CrossCheck {
    public static void main(String[] args) {
        Solution s = new Solution();
        for (int mask = 0; mask < 512; mask++) {
            int[][] grid = new int[3][3];
            int[][] dist = new int[9][9];
            for (int a = 0; a < 9; a++) {
                grid[a/3][a%3] = (mask >> a) & 1;
                for (int b = 0; b < 9; b++) {
                    boolean clear = ((mask >> a) & 1) == 0 && ((mask >> b) & 1) == 0;
                    boolean adjacent = Math.abs(a/3-b/3) <= 1 && Math.abs(a%3-b%3) <= 1;
                    dist[a][b] = clear && adjacent ? (a == b ? 0 : 1) : 100;
                }
            }
            for (int k = 0; k < 9; k++)
                for (int a = 0; a < 9; a++)
                    for (int b = 0; b < 9; b++)
                        dist[a][b] = Math.min(dist[a][b],dist[a][k]+dist[k][b]);
            int expected = dist[0][8] == 100 ? -1 : dist[0][8]+1;
            if (s.shortestPathBinaryMatrix(grid) != expected) throw new AssertionError(mask);
        }
    }
}
