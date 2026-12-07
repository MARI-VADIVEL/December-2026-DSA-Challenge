class Solution {
    public int smallestDivisor(int[] nums, int threshold) {
        int low = 1, high = 1;
        for (int value : nums) high = Math.max(high, value);
        while (low < high) {
            int mid = low + (high - low) / 2;
            long sum = 0;
            for (int value : nums) sum += (value - 1) / mid + 1;
            if (sum <= threshold) high = mid;
            else low = mid + 1;
        }
        return low;
    }
}
