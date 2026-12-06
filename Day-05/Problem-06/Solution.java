class Solution {
    public int subarraysDivByK(int[] nums, int k) {
        int[] frequency = new int[k];
        frequency[0] = 1;
        int remainder = 0, count = 0;
        for (int value : nums) {
            remainder = Math.floorMod(remainder + value, k);
            count += frequency[remainder];
            frequency[remainder]++;
        }
        return count;
    }
}
