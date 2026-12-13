class CrossCheck {
    public static void main(String[] args) {
        Solution s = new Solution();
        for (int mask = 0; mask < 64; mask++) {
            int[] ops = new int[6];
            String word = "a";
            for (int i = 0; i < ops.length; i++) {
                ops[i] = (mask >> i) & 1;
                StringBuilder next = new StringBuilder(word);
                for (char c : word.toCharArray()) {
                    next.append((char) ('a' + (c - 'a' + ops[i]) % 26));
                }
                word = next.toString();
            }
            for (int i = 0; i < word.length(); i++) {
                if (s.kthCharacter(i + 1, ops) != word.charAt(i)) throw new AssertionError(mask + "," + i);
            }
        }
    }
}
