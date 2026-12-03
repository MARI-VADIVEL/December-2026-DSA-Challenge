class BoundaryTest {
    public static void main(String[] args) {
        Solution solution = new Solution();
        int groups = 20000;
        String corridor = "SSPPP".repeat(groups);
        int expected = java.math.BigInteger.valueOf(4).modPow(java.math.BigInteger.valueOf(groups - 1),
                java.math.BigInteger.valueOf(1000000007)).intValue();
        if (solution.numberOfWays(corridor) != expected) throw new AssertionError("modular product");
    }
}
