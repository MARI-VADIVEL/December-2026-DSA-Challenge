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
        Random random = new Random(684);
        for (int mask = 0; mask < 64; mask++) {
            int[][] original = graph(mask);
            if (original.length != 4 || reachable(0,original) != 15) continue;
            for (int trial = 0; trial < 20; trial++) {
                List<int[]> order = new ArrayList<>(Arrays.asList(original));
                Collections.shuffle(order,random);
                int[][] input = order.stream().map(e -> new int[]{e[0]+1,e[1]+1}).toArray(int[][]::new);
                for (int i = 3; i >= 0; i--) {
                    List<int[]> rest = new ArrayList<>(order);
                    rest.remove(i);
                    if (reachable(0,rest.toArray(int[][]::new)) != 15) continue;
                    if (!Arrays.equals(input[i],s.findRedundantConnection(input))) throw new AssertionError(mask);
                    break;
                }
            }
        }
    }
}
