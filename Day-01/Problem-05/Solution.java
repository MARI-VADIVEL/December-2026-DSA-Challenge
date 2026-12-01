// AI-assisted reference solution for Java 17.
import java.util.*;

class Solution {
    public long countBadPairs(int[] nums) {
        Map<Integer, Integer> counts = new HashMap<>();
        long bad = 0;
        for (int j = 0; j < nums.length; j++) {
            int key = nums[j] - j;
            int matching = counts.getOrDefault(key, 0);
            bad += j - matching;
            counts.put(key, matching + 1);
        }
        return bad;
    }
}
