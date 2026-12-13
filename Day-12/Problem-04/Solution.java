class Solution {
    public int lastRemaining(int n) {
        if (n == 1) {
            return 1;
        }
        int half = n / 2;
        int mirrored = half + 1 - lastRemaining(half);
        return 2 * mirrored;
    }
}
