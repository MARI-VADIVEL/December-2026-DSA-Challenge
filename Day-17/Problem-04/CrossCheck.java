import java.util.*;

class CrossCheck {
    public static void main(String[] args) {
        Solution s = new Solution();
        for (int mask = 0; mask < 64; mask++) {
            int[][] matrix = new int[4][4];
            int bit = 0;
            for (int i = 0; i < 4; i++) {
                for (int j = i + 1; j < 4; j++) {
                    matrix[i][j] = matrix[j][i] = (mask >> bit++) & 1;
                }
            }
            int[][] graph = new int[4][];
            for (int i = 0; i < 4; i++) {
                int[] row = matrix[i];
                graph[i] = java.util.stream.IntStream.range(0, 4).filter(j -> row[j] == 1).toArray();
            }
            boolean possible = false;
            for (int partition = 0; partition < 16; partition++) {
                boolean valid = true;
                for (int i = 0; i < 4; i++)
                    for (int j : graph[i])
                        if (((partition >> i) & 1) == ((partition >> j) & 1)) valid = false;
                possible |= valid;
            }
            if (s.isBipartite(graph) != possible) throw new AssertionError(mask);
        }
    }
}
