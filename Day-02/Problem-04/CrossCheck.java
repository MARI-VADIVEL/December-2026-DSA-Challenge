class CrossCheck {
    static boolean partition(String word, int remaining, int groups) {
        if (groups == 0) return remaining == 0;
        if (Integer.bitCount(remaining) < groups) return false;
        for (int subset = remaining; subset != 0; subset = (subset - 1) & remaining) {
            int parity = 0;
            for (int i = 0; i < word.length(); i++) {
                if ((subset & (1 << i)) != 0) parity ^= 1 << (word.charAt(i) - 'a');
            }
            if (Integer.bitCount(parity) <= 1 && partition(word, remaining ^ subset, groups - 1)) return true;
        }
        return false;
    }

    public static void main(String[] args) {
        Solution solution = new Solution();
        String[] words = {"a", "ab", "aabc", "aaaab", "abbccd", "abcabc"};
        for (String word : words) {
            for (int k = 1; k <= word.length() + 1; k++) {
                boolean expected = partition(word, (1 << word.length()) - 1, k);
                if (solution.canConstruct(word, k) != expected) throw new AssertionError(word + "/" + k);
            }
        }
    }
}
