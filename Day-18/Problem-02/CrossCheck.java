import java.util.*;

class CrossCheck {
    private static boolean covers(int subset, List<List<Integer>> edges) {
        for (int pass = 0; pass < 4; pass++)
            for (List<Integer> edge : edges)
                if ((subset & (1 << edge.get(0))) != 0) subset |= 1 << edge.get(1);
        return subset == 15;
    }
    public static void main(String[] args) {
        Solution s = new Solution();
        for (int mask = 1; mask < 64; mask++) {
            List<List<Integer>> edges = new ArrayList<>();
            int bit = 0;
            for (int a = 0; a < 4; a++)
                for (int b = a + 1; b < 4; b++)
                    if ((mask & (1 << bit++)) != 0) edges.add(List.of(a,b));
            List<Integer> got = s.findSmallestSetOfVertices(4,edges);
            int chosen = 0;
            for (int vertex : got) chosen |= 1 << vertex;
            if (!covers(chosen,edges)) throw new AssertionError(mask);
            for (int subset = 0; subset < 16; subset++)
                if (Integer.bitCount(subset) < got.size() && covers(subset,edges))
                    throw new AssertionError(mask);
        }
    }
}
