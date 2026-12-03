class CrossCheck {
    static int best(String word) {
        int n = word.length(), answer = n;
        if (n < 2 || word.charAt(0) != word.charAt(n - 1)) return n;
        char edge = word.charAt(0);
        for (int left = 1; left < n && word.charAt(left - 1) == edge; left++) {
            for (int end = n - 1; end >= left && word.charAt(end) == edge; end--) {
                answer = Math.min(answer, best(word.substring(left, end)));
            }
        }
        return answer;
    }

    public static void main(String[] args) {
        Solution solution = new Solution();
        for (int mask = 0; mask < 128; mask++) {
            StringBuilder word = new StringBuilder();
            for (int i = 0; i < 7; i++) word.append((mask & (1 << i)) == 0 ? 'a' : 'c');
            if (solution.minimumLength(word.toString()) != best(word.toString())) throw new AssertionError(word);
        }
    }
}
