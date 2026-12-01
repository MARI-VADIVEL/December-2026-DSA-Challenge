// AI-assisted reference solution for Java 17.
class Solution {
    public int[] numberOfPairs(int[] nums) {
        boolean[] waiting = new boolean[101];
        int pairs = 0;
        for (int value : nums) {
            if (waiting[value]) {
                pairs++;
            }
            waiting[value] = !waiting[value];
        }
        return new int[]{pairs, nums.length - 2 * pairs};
    }
}
