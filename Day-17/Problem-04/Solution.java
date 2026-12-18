import java.util.ArrayDeque;

class Solution {
    public boolean isBipartite(int[][] graph) {
        int[] color = new int[graph.length];
        ArrayDeque<Integer> queue = new ArrayDeque<>();
        for (int seed = 0; seed < graph.length; seed++) {
            if (color[seed] != 0) continue;
            color[seed] = 1;
            queue.add(seed);
            while (!queue.isEmpty()) {
                int node = queue.remove();
                for (int neighbor : graph[node]) {
                    if (color[neighbor] == color[node]) return false;
                    if (color[neighbor] != 0) continue;
                    color[neighbor] = -color[node];
                    queue.add(neighbor);
                }
            }
        }
        return true;
    }
}
