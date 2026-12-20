import java.util.*;

class CrossCheck {
    private static int[][] graph(int mask) {
        List<int[]> edges = new ArrayList<>();
        int bit = 0;
        for (int i = 0; i < 4; i++)
            for (int j = i + 1; j < 4; j++)
                if ((mask & (1 << bit++)) != 0) edges.add(new int[]{i,j});
        return edges.toArray(int[][]::new);
    }
    private static int reachable(int start, int[][] edges) {
        int seen = 1 << start;
        for (int pass = 0; pass < 4; pass++)
            for (int[] edge : edges) {
                int pair = (1 << edge[0]) | (1 << edge[1]);
                if ((pair & seen) != 0) seen |= pair;
            }
        return seen;
    }
    public static void main(String[] args) {
        Solution s = new Solution();
        for (int mask = 0; mask < 64; mask++) {
            int[][] edges = graph(mask);
            for (int a = 0; a < 4; a++)
                for (int b = 0; b < 4; b++)
                    if (s.validPath(4,edges,a,b) != ((reachable(a,edges) & (1 << b)) != 0))
                        throw new AssertionError(mask);
        }
    }
}
