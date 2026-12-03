class BoundaryTest {
    public static void main(String[] args) {
        Solution solution = new Solution();
        if (solution.minimumLength("a".repeat(100000)) != 0) throw new AssertionError("crossing pointers");
        String middle = "a".repeat(49999) + "bc" + "a".repeat(49999);
        if (solution.minimumLength(middle) != 2) throw new AssertionError("distinct middle");
    }
}
