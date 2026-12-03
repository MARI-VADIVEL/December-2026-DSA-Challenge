class BoundaryTest {
    public static void main(String[] args) {
        Solution solution = new Solution();
        String balanced = "az".repeat(500);
        if (!solution.areOccurrencesEqual(balanced)) throw new AssertionError("equal endpoints");
        if (solution.areOccurrencesEqual(balanced.substring(1))) throw new AssertionError("one fewer a");
    }
}
