import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<Integer> eventualSafeNodes(int[][] graph) {
        int n = graph.length;
        List<List<Integer>> parents = new ArrayList<>();
        for (int i = 0; i < n; i++) parents.add(new ArrayList<>());
        int[] unresolved = new int[n];
        ArrayDeque<Integer> safe = new ArrayDeque<>();
        for (int i = 0; i < n; i++) {
            unresolved[i] = graph[i].length;
            if (unresolved[i] == 0) safe.add(i);
            for (int next : graph[i]) parents.get(next).add(i);
        }
        while (!safe.isEmpty()) {
            int node = safe.remove();
            for (int parent : parents.get(node))
                if (--unresolved[parent] == 0) safe.add(parent);
        }
        List<Integer> result = new ArrayList<>();
        for (int i = 0; i < n; i++)
            if (unresolved[i] == 0) result.add(i);
        return result;
    }
}
