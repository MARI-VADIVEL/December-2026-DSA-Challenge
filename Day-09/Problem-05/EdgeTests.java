class EdgeTests {
    public static void main(String[] args) {
        Solution s = new Solution();
        if (!(s.longestValidParentheses("") == 0)) {
            throw new AssertionError("Empty");
        }
        if (!(s.longestValidParentheses(")()())") == 4)) {
            throw new AssertionError("Boundary reset");
        }
        if (!(s.longestValidParentheses("(()())") == 6)) {
            throw new AssertionError("Nested");
        }
        if (!(s.longestValidParentheses("(()") == 2)) {
            throw new AssertionError("Extra opening");
        }
    }
}
