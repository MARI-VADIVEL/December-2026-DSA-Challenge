class Solution {
    public int[] mostCompetitive(int[] nums, int k) {
        int[] chosen = new int[k];
        int size = 0;
        for (int i = 0; i < nums.length; i++) {
            while (size > 0 && chosen[size - 1] > nums[i]
                    && size - 1 + nums.length - i >= k) {
                size--;
            }
            if (size < k) {
                chosen[size++] = nums[i];
            }
        }
        return chosen;
    }
}
