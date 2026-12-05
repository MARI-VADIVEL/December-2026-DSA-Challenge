import java.util.HashMap;

class Solution {
    public int maxSubarrayLength(int[] nums, int k) {
        HashMap<Integer, Integer> counts = new HashMap<>();
        int left = 0, best = 0;
        for (int right = 0; right < nums.length; right++) {
            int value = nums[right];
            counts.put(value, counts.getOrDefault(value, 0) + 1);
            while (counts.get(value) > k) {
                int old = nums[left++];
                counts.put(old, counts.get(old) - 1);
            }
            best = Math.max(best, right - left + 1);
        }
        return best;
    }
}
