class CapacityTest {
    public static void main(String[] args) {
        String nested = "a".repeat(9999) + "b".repeat(10000) + "a".repeat(80001);
        String expected = "";
        if (!new Solution().removeDuplicates(nested, 10000).equals(expected))
            throw new AssertionError("Full-length cascade");
        String alternating = "ab".repeat(50000);
        if (!new Solution().removeDuplicates(alternating, 2).equals(alternating))
            throw new AssertionError("Full surviving prefix");
    }
}
