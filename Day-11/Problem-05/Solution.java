import java.util.ArrayDeque;
import java.util.Deque;

class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        int[] answer = new int[nums.length - k + 1];
        Deque<Integer> candidates = new ArrayDeque<>();
        for (int right = 0; right < nums.length; right++) {
            int left = right - k + 1;
            if (!candidates.isEmpty() && candidates.getFirst() < left) candidates.removeFirst();
            while (!candidates.isEmpty() && nums[candidates.getLast()] <= nums[right]) {
                candidates.removeLast();
            }
            candidates.addLast(right);
            if (left >= 0) answer[left] = nums[candidates.getFirst()];
        }
        return answer;
    }
}
