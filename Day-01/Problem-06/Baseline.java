// AI-assisted comparison implementation.
// Rebuild the active-color set after every query. O(q²) expected time and O(q) live space. Use as a small-input oracle.
import java.util.*;

class Baseline {
    public int[] queryResults(int limit, int[][] queries) {
        Map<Integer, Integer> painted = new HashMap<>();
        int[] result = new int[queries.length];
        for (int i = 0; i < queries.length; i++) {
            painted.put(queries[i][0], queries[i][1]);
            result[i] = new HashSet<>(painted.values()).size();
        }
        return result;
    }
}
