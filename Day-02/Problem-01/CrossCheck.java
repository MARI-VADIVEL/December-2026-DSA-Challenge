class CrossCheck {
    public static void main(String[] args) {
        Solution solution = new Solution();
        for (int mask = 0; mask < 256; mask++) {
            StringBuilder word = new StringBuilder();
            for (int bit = 0; bit < 8; bit++) word.append((mask & (1 << bit)) == 0 ? 'a' : 'z');
            int a = Integer.bitCount(mask);
            boolean expected = a == 0 || a == 4 || a == 8;
            if (solution.areOccurrencesEqual(word.toString()) != expected) throw new AssertionError(word);
        }
    }
}
