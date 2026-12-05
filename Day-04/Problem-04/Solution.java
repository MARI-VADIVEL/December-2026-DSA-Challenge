import java.util.HashMap;

class Solution {
    public long maximumSubarraySum(int[] nums, int k) {
        HashMap<Integer, Integer> counts = new HashMap<>();
        long sum = 0, best = 0;
        for (int right = 0; right < nums.length; right++) {
            int value = nums[right];
            counts.put(value, counts.getOrDefault(value, 0) + 1);
            sum += value;
            if (right >= k) {
                int old = nums[right - k];
                int remaining = counts.get(old) - 1;
                if (remaining == 0) counts.remove(old);
                else counts.put(old, remaining);
                sum -= old;
            }
            if (counts.size() == k) best = Math.max(best, sum);
        }
        return best;
    }
}
