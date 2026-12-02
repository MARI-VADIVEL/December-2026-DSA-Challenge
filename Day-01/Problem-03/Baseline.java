// AI-assisted comparison implementation.
// Sorting makes duplicates and neighbors adjacent. O(n log n) time and O(n) additional space for the copy and output.
import java.util.*;

class Baseline {
    public List<Integer> findLonely(int[] nums) {
        int[] ordered = nums.clone();
        Arrays.sort(ordered);
        List<Integer> result = new ArrayList<>();
        for (int i = 0; i < ordered.length; i++) {
            boolean leftClear = i == 0 || ordered[i] - ordered[i - 1] > 1;
            boolean rightClear = i + 1 == ordered.length || ordered[i + 1] - ordered[i] > 1;
            if (leftClear && rightClear) result.add(ordered[i]);
        }
        return result;
    }
}
