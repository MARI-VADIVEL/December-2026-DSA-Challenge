class Solution {
    public int smallestDistancePair(int[] nums, int k) {
        java.util.Arrays.sort(nums);
        int low = 0, high = nums[nums.length - 1] - nums[0];
        while (low < high) {
            int mid = low + (high - low) / 2;
            int left = 0, pairs = 0;
            for (int right = 0; right < nums.length; right++) {
                while (nums[right] - nums[left] > mid) left++;
                pairs += right - left;
            }
            if (pairs >= k) high = mid;
            else low = mid + 1;
        }
        return low;
    }
}
