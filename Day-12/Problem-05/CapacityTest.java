class CapacityTest {
    public static void main(String[] args) {
        Solution s = new Solution();
        int[] ops = new int[100];
        ops[45] = 1;
        ops[99] = 1;
        long boundary = 1L << 45;
        if (s.kthCharacter(boundary, ops) != 'a') throw new AssertionError("Before copy");
        if (s.kthCharacter(boundary + 1, ops) != 'b') throw new AssertionError("Inside copy");
        if (s.kthCharacter(100_000_000_000_000L, ops) != 'a') throw new AssertionError("Maximum k");
    }
}
