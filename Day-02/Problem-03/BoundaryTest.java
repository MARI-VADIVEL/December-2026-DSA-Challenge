class BoundaryTest {
    public static void main(String[] args) {
        Solution solution = new Solution();
        String first = "a".repeat(50000);
        if (solution.minSteps(first, "z".repeat(50000)) != 50000) throw new AssertionError("disjoint");
        if (solution.minSteps(first, first) != 0) throw new AssertionError("identical");
    }
}
