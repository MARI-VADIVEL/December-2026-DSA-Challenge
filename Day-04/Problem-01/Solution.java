class Solution {
    public int minimumRecolors(String blocks, int k) {
        int white = 0, best = k;
        for (int right = 0; right < blocks.length(); right++) {
            if (blocks.charAt(right) == 'W') white++;
            if (right >= k && blocks.charAt(right - k) == 'W') white--;
            if (right >= k - 1) best = Math.min(best, white);
        }
        return best;
    }
}
