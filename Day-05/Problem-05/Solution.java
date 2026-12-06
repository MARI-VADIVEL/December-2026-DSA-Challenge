class Solution {
    public int findMaxLength(int[] nums) {
        int n = nums.length;
        int[] earliest = new int[2 * n + 1];
        java.util.Arrays.fill(earliest, -2);
        int balance = 0, best = 0;
        earliest[n] = -1;
        for (int i = 0; i < n; i++) {
            balance += nums[i] == 0 ? -1 : 1;
            int key = balance + n;
            if (earliest[key] == -2) earliest[key] = i;
            else best = Math.max(best, i - earliest[key]);
        }
        return best;
    }
}
