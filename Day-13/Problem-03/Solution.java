class Solution {
    public int numTilePossibilities(String tiles) {
        int[] remaining = new int[26];
        for (char letter : tiles.toCharArray()) remaining[letter - 'A']++;
        return extend(remaining);
    }

    private int extend(int[] remaining) {
        int total = 0;
        for (int i = 0; i < remaining.length; i++) {
            if (remaining[i] == 0) continue;
            remaining[i]--;
            total += 1 + extend(remaining);
            remaining[i]++;
        }
        return total;
    }
}
