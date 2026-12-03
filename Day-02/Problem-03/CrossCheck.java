class CrossCheck {
    static String word(int bits) {
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < 5; i++) result.append((bits & (1 << i)) == 0 ? 'a' : 'b');
        return result.toString();
    }

    public static void main(String[] args) {
        Solution solution = new Solution();
        for (int a = 0; a < 32; a++) {
            for (int b = 0; b < 32; b++) {
                String first = word(a), second = word(b);
                int expected = Math.abs(Integer.bitCount(a) - Integer.bitCount(b));
                if (solution.minSteps(first, second) != expected) throw new AssertionError(first + "/" + second);
            }
        }
    }
}
