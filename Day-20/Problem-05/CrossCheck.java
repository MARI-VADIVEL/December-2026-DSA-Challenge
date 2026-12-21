import java.util.*;

class CrossCheck {
    public static void main(String[] args) {
        Solution s = new Solution();
        for (int mask = 0; mask < 128; mask++) {
            int[][] grid = new int[3][3];
            for (int i = 1; i < 8; i++) grid[i/3][i%3] = (mask >> (i-1)) & 1;
            int best = 7;
            for (int removed = 0; removed < 128; removed++) {
                if ((removed & ~mask) != 0 || Integer.bitCount(removed) >= best) continue;
                int blocked = (mask & ~removed) << 1;
                int seen = 1;
                for (int pass = 0; pass < 9; pass++)
                    for (int a = 0; a < 9; a++)
                        for (int b = 0; b < 9; b++)
                            if ((seen & (1 << a)) != 0 && (blocked & (1 << b)) == 0 &&
                                Math.abs(a/3-b/3)+Math.abs(a%3-b%3) == 1) seen |= 1 << b;
                if ((seen & (1 << 8)) != 0) best = Integer.bitCount(removed);
            }
            if (s.minimumObstacles(grid) != best) throw new AssertionError(mask);
        }
    }
}
