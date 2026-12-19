import java.util.*;

class CrossCheck {
    public static void main(String[] args) {
        Solution s = new Solution();
        for (int mask = 1; mask < 512; mask++) {
            boolean[][] reach = new boolean[3][3];
            List<List<Integer>> neighbors = new ArrayList<>();
            for (int i = 0; i < 3; i++) {
                neighbors.add(new ArrayList<>());
                for (int j = 0; j < 3; j++) {
                    if ((mask & (1 << (3*i+j))) == 0) continue;
                    reach[i][j] = true;
                    neighbors.get(i).add(j);
                }
            }
            for (int k = 0; k < 3; k++)
                for (int i = 0; i < 3; i++)
                    for (int j = 0; j < 3; j++)
                        reach[i][j] |= reach[i][k] && reach[k][j];
            int[][] graph = new int[3][];
            List<Integer> expected = new ArrayList<>();
            for (int i = 0; i < 3; i++) {
                graph[i] = neighbors.get(i).stream().mapToInt(Integer::intValue).toArray();
                boolean unsafe = false;
                for (int j = 0; j < 3; j++) unsafe |= reach[i][j] && reach[j][j];
                if (!unsafe) expected.add(i);
            }
            if (!s.eventualSafeNodes(graph).equals(expected)) throw new AssertionError(mask);
        }
    }
}
