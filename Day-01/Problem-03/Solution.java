// AI-assisted reference solution for Java 17.
import java.util.*;

class Solution {
    public List<Integer> findLonely(int[] nums) {
        Map<Integer, Integer> counts = new HashMap<>();
        for (int value : nums) {
            counts.merge(value, 1, Integer::sum);
        }
        List<Integer> result = new ArrayList<>();
        for (int value : nums) {
            if (counts.get(value) == 1 && !counts.containsKey(value - 1)
                    && !counts.containsKey(value + 1)) {
                result.add(value);
            }
        }
        return result;
    }
}
