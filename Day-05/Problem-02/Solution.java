class Solution {
    public int[] leftRightDifference(int[] nums) {
        int right = 0, left = 0;
        for (int value : nums) right += value;
        int[] answer = new int[nums.length];
        for (int i = 0; i < nums.length; i++) {
            right -= nums[i];
            answer[i] = Math.abs(left - right);
            left += nums[i];
        }
        return answer;
    }
}
