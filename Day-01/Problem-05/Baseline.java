// AI-assisted comparison implementation.
// Compare the defining equation once per pair. O(n²) time, O(1) extra space. Run on short inputs only.
import java.util.*;

class Baseline {
    public long countBadPairs(int[] nums) {
        long count = 0;
        for (int right = 1; right < nums.length; right++) {
            for (int left = 0; left < right; left++) {
                if (nums[right] - nums[left] != right - left) count++;
            }
        }
        return count;
    }
}
