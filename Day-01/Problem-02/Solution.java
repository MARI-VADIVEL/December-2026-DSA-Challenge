// AI-assisted reference solution for Java 17.
import java.util.*;

class Solution {
    public int findMaxK(int[] nums) {
        Set<Integer> seen = new HashSet<>();
        int best = -1;
        for (int value : nums) {
            if (seen.contains(-value)) {
                best = Math.max(best, Math.abs(value));
            }
            seen.add(value);
        }
        return best;
    }
}
