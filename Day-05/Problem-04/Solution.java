class Solution {
    public int waysToSplitArray(int[] nums) {
        long total = 0, left = 0;
        for (int value : nums) total += value;
        int ways = 0;
        for (int i = 0; i < nums.length - 1; i++) {
            left += nums[i];
            if (left >= total - left) ways++;
        }
        return ways;
    }
}
