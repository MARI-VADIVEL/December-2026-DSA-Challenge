// AI-assisted reference solution for Java 17.
import java.util.*;

class Solution {
    public int[] queryResults(int limit, int[][] queries) {
        Map<Integer, Integer> ballColor = new HashMap<>();
        Map<Integer, Integer> counts = new HashMap<>();
        int[] result = new int[queries.length];
        for (int i = 0; i < queries.length; i++) {
            int ball = queries[i][0];
            int color = queries[i][1];
            Integer oldColor = ballColor.put(ball, color);
            if (oldColor != null && counts.merge(oldColor, -1, Integer::sum) == 0) {
                counts.remove(oldColor);
            }
            counts.merge(color, 1, Integer::sum);
            result[i] = counts.size();
        }
        return result;
    }
}
