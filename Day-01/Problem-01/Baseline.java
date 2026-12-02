// AI-assisted comparison implementation.
// Count each value, then add its complete pairs. O(n + 101) time and 101 counters. Useful when you also need the histogram.
import java.util.*;

class Baseline {
    public int[] numberOfPairs(int[] nums) {
        int[] counts = new int[101];
        for (int value : nums) counts[value]++;
        int pairs = 0;
        for (int count : counts) pairs += count / 2;
        return new int[]{pairs, nums.length - 2 * pairs};
    }
}
