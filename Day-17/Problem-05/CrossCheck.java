import java.util.*;

class CrossCheck {
    private static int walk(int[][] graph, int node, int mask, int distance) {
        if (mask == 15) return distance;
        if (distance == 6) return 7;
        int best = 7;
        for (int next : graph[node])
            best = Math.min(best, walk(graph, next, mask | (1 << next), distance + 1));
        return best;
    }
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
            int best = 7;
            for (int start = 0; start < 4; start++)
                best = Math.min(best, walk(graph, start, 1 << start, 0));
            if (best <= 6 && s.shortestPathLength(graph) != best) throw new AssertionError(mask);
        }
    }
}
