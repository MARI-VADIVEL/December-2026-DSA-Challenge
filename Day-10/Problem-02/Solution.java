class Solution {
    public int maxWidthRamp(int[] nums) {
        int[] left = new int[nums.length];
        int size = 0;
        for (int i = 0; i < nums.length; i++) {
            if (size == 0 || nums[i] < nums[left[size - 1]]) {
                left[size++] = i;
            }
        }
        int best = 0;
        for (int j = nums.length - 1; j >= 0 && size > 0; j--) {
            while (size > 0 && nums[left[size - 1]] <= nums[j]) {
                best = Math.max(best, j - left[--size]);
            }
        }
        return best;
    }
}
