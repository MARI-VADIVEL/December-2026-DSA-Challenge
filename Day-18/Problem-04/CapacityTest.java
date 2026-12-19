import java.util.*;

class CapacityTest {
    public static void main(String[] args) {
        Solution s = new Solution();
        int n = 10000;
        int[][] graph = new int[n][];
        for (int i = 0; i < n - 1; i++) graph[i] = new int[]{i + 1};
        graph[n - 1] = new int[0];
        List<Integer> safe = s.eventualSafeNodes(graph);
        if (safe.size() != n) throw new AssertionError();
        for (int i = 0; i < n; i++) if (safe.get(i) != i) throw new AssertionError(i);
    }
}
