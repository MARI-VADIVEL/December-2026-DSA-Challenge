// AI-assisted comparison implementation.
// Search for each positive value's opposite directly. O(n²) worst-case time and O(1) extra space; useful as a small-input oracle.
import java.util.*;

class Baseline {
    public int findMaxK(int[] nums) {
        int best = -1;
        for (int positive : nums) {
            if (positive <= best || positive <= 0) continue;
            for (int candidate : nums) {
                if (candidate == -positive) {
                    best = positive;
                    break;
                }
            }
        }
        return best;
    }
}
