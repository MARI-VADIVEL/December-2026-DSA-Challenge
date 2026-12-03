class BoundaryTest {
    public static void main(String[] args) {
        Solution solution = new Solution();
        if (!solution.digitCount("6210001000")) throw new AssertionError("all ten positions");
        if (solution.digitCount("6210001001")) throw new AssertionError("changed digit nine claim");
    }
}
