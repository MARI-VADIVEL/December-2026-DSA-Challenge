import java.util.*;

class CrossCheck {
    public static void main(String[] args) {
        Solution s = new Solution();
        for (int mask = 0; mask < 32; mask++) {
            StringBuilder tiles = new StringBuilder();
            for (int i = 0; i < 5; i++) tiles.append((mask & (1 << i)) == 0 ? 'A' : 'B');
            Set<String> words = new HashSet<>();
            enumerate(tiles.toString(), "", 0, words);
            if (s.numTilePossibilities(tiles.toString()) != words.size()) throw new AssertionError(tiles);
        }
    }
    private static void enumerate(String tiles, String prefix, int used, Set<String> words) {
        for (int i = 0; i < tiles.length(); i++) {
            int bit = 1 << i;
            if ((used & bit) != 0) continue;
            String next = prefix + tiles.charAt(i);
            words.add(next);
            enumerate(tiles, next, used | bit, words);
        }
    }
}
