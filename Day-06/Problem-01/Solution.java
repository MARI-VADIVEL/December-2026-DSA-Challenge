class Solution {
    public int maximumCount(int[] nums) {
        int negatives = lowerBound(nums, 0);
        int positives = nums.length - lowerBound(nums, 1);
        return Math.max(negatives, positives);
    }

    private int lowerBound(int[] nums, int target) {
        int low = 0, high = nums.length;
        while (low < high) {
            int mid = low + (high - low) / 2;
            if (nums[mid] < target) low = mid + 1;
            else high = mid;
        }
        return low;
    }
}
