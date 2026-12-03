class BoundaryTest {
    public static void main(String[] args) {
        Solution solution = new Solution();
        String text = "&amp;".repeat(20000);
        if (!"&".repeat(20000).equals(solution.entityParser(text))) throw new AssertionError("adjacent tokens");
        String partial = "x".repeat(99997) + "&lt";
        if (!partial.equals(solution.entityParser(partial))) throw new AssertionError("unfinished token");
    }
}
