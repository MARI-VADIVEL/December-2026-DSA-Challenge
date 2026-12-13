class Solution {
    public int subsetXORSum(int[] nums) {
        int presentBits = 0;
        for (int value : nums) {
            presentBits |= value;
        }
        return presentBits << (nums.length - 1);
    }
}
