class CrossCheck {
    static void visit(String input) {
        if (!input.isEmpty()) {
            String expected = input;
            while (true) {
                String next = expected.replace("aA", "").replace("Aa", "")
                                      .replace("bB", "").replace("Bb", "");
                if (expected.equals(next)) break;
                expected = next;
            }
            if (!new Solution().makeGood(input).equals(expected)) throw new AssertionError(input);
        }
        if (input.length() < 6) {
            for (char c : "aAbB".toCharArray()) visit(input + c);
        }
    }

    public static void main(String[] args) {
        visit("");
    }
}
