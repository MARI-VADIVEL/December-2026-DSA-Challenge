import java.util.*;

class CrossCheck {
    private static boolean connected(int[][] edges, int keep, int traveler) {
        int seen = 1;
        for (int pass = 0; pass < 3; pass++)
            for (int i = 0; i < edges.length; i++) {
                int[] e = edges[i];
                if ((keep & (1 << i)) == 0 || (e[0] != 3 && e[0] != traveler)) continue;
                int pair = (1 << (e[1]-1)) | (1 << (e[2]-1));
                if ((seen & pair) != 0) seen |= pair;
            }
        return seen == 7;
    }
    public static void main(String[] args) {
        Solution s = new Solution();
        for (int mask = 1; mask < 512; mask++) {
            List<int[]> selected = new ArrayList<>();
            int bit = 0;
            for (int type = 1; type <= 3; type++)
                for (int a = 1; a <= 3; a++)
                    for (int b = a+1; b <= 3; b++)
                        if ((mask & (1 << bit++)) != 0) selected.add(new int[]{type,a,b});
            int[][] edges = selected.toArray(int[][]::new);
            int best = -1;
            for (int keep = 0; keep < (1 << edges.length); keep++)
                if (connected(edges,keep,1) && connected(edges,keep,2))
                    best = Math.max(best,edges.length-Integer.bitCount(keep));
            if (s.maxNumEdgesToRemove(3,edges) != best) throw new AssertionError(mask);
        }
    }
}
