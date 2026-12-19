import java.util.*;

class CrossCheck {
    private static int longest(int node, List<int[]> edges, int[] durations) {
        int tail = 0;
        for (int[] edge : edges)
            if (edge[0] == node) tail = Math.max(tail,longest(edge[1],edges,durations));
        return durations[node-1] + tail;
    }
    public static void main(String[] args) {
        Solution s = new Solution();
        int[] durations = {2,7,3,5};
        for (int mask = 0; mask < 64; mask++) {
            List<int[]> edges = new ArrayList<>();
            int bit = 0;
            for (int i = 1; i <= 4; i++)
                for (int j = i+1; j <= 4; j++)
                    if ((mask & (1 << bit++)) != 0) edges.add(new int[]{i,j});
            int best = 0;
            for (int start = 1; start <= 4; start++)
                best = Math.max(best,longest(start,edges,durations));
            if (s.minimumTime(4,edges.toArray(int[][]::new),durations) != best)
                throw new AssertionError(mask);
        }
    }
}
