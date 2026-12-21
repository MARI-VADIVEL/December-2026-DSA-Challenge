import java.util.*;

class CrossCheck {
    public static void main(String[] args) {
        Solution s = new Solution();
        Random random = new Random(743);
        for (int trial = 0; trial < 300; trial++) {
            int n = 2 + random.nextInt(6);
            List<int[]> edges = new ArrayList<>();
            for (int a = 1; a <= n; a++)
                for (int b = 1; b <= n; b++)
                    if (a != b && random.nextBoolean()) edges.add(new int[]{a,b,random.nextInt(8)});
            if (edges.isEmpty()) continue;
            int[][] times = edges.toArray(int[][]::new);
            for (int start = 1; start <= n; start++) {
                int[] dist = new int[n];
                Arrays.fill(dist,10000);
                dist[start-1] = 0;
                for (int pass = 1; pass < n; pass++)
                    for (int[] e : times)
                        dist[e[1]-1] = Math.min(dist[e[1]-1],dist[e[0]-1]+e[2]);
                int last = Arrays.stream(dist).max().orElseThrow();
                if (s.networkDelayTime(times,n,start) != (last == 10000 ? -1 : last))
                    throw new AssertionError(trial);
            }
        }
    }
}
