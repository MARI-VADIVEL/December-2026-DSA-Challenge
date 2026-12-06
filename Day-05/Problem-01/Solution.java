class Solution {
    public int largestAltitude(int[] gain) {
        int current = 0, best = 0;
        for (int change : gain) {
            current += change;
            best = Math.max(best, current);
        }
        return best;
    }
}
