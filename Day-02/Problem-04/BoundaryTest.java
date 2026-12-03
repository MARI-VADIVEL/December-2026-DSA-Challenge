class BoundaryTest {
    public static void main(String[] args) {
        Solution solution = new Solution();
        String word = "a".repeat(99999) + "b";
        if (solution.canConstruct(word, 1)) throw new AssertionError("two odd counts");
        if (!solution.canConstruct(word, 100000)) throw new AssertionError("one letter per group");
    }
}
