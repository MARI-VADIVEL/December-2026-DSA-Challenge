class CrossCheck {
    static void visit(String input) {
        int expected = 0;
        for (int start = 0; start < input.length(); start++) {
            int balance = 0;
            for (int end = start; end < input.length(); end++) {
                balance += input.charAt(end) == '(' ? 1 : -1;
                if (balance < 0) break;
                if (balance == 0) expected = Math.max(expected, end - start + 1);
            }
        }
        if (new Solution().longestValidParentheses(input) != expected ||
                CounterScan.longest(input) != expected) throw new AssertionError(input);
        if (input.length() < 11) {
            visit(input + "(");
            visit(input + ")");
        }
    }

    public static void main(String[] args) {
        visit("");
    }
}
