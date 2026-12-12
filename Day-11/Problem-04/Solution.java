import java.util.ArrayDeque;
import java.util.Deque;

class Solution {
    public int longestSubarray(int[] nums, int limit) {
        Deque<Integer> maxima = new ArrayDeque<>();
        Deque<Integer> minima = new ArrayDeque<>();
        int left = 0;
        int best = 0;
        for (int right = 0; right < nums.length; right++) {
            while (!maxima.isEmpty() && nums[maxima.peekLast()] <= nums[right]) maxima.removeLast();
            while (!minima.isEmpty() && nums[minima.peekLast()] >= nums[right]) minima.removeLast();
            maxima.addLast(right);
            minima.addLast(right);
            while (nums[maxima.getFirst()] - nums[minima.getFirst()] > limit) {
                if (maxima.getFirst() == left) maxima.removeFirst();
                if (minima.getFirst() == left) minima.removeFirst();
                left++;
            }
            best = Math.max(best, right - left + 1);
        }
        return best;
    }
}
