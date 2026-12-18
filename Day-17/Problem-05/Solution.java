import java.util.ArrayDeque;

class Solution {
    private record State(int node, int mask) {}

    public int shortestPathLength(int[][] graph) {
        int masks = 1 << graph.length;
        boolean[][] seen = new boolean[graph.length][masks];
        ArrayDeque<State> queue = new ArrayDeque<>();
        for (int start = 0; start < graph.length; start++) {
            int mask = 1 << start;
            seen[start][mask] = true;
            queue.add(new State(start, mask));
        }
        for (int distance = 0; !queue.isEmpty(); distance++) {
            int layerSize = queue.size();
            for (int i = 0; i < layerSize; i++) {
                State current = queue.remove();
                if (current.mask == masks - 1) return distance;
                for (int next : graph[current.node]) {
                    int mask = current.mask | (1 << next);
                    if (seen[next][mask]) continue;
                    seen[next][mask] = true;
                    queue.add(new State(next, mask));
                }
            }
        }
        throw new IllegalArgumentException("Graph must be connected");
    }
}
