class CapacityTest {
    public static void main(String[] args) {
        int n = 30000;
        int[] values = new int[n];
        java.util.Arrays.fill(values, 30000);
        int middle = n / 2;
        values[middle]--;
        // Every range starts with minimum 30000. Ranges crossing middle lose one.
        long ranges = (long) n * (n + 1) / 2;
        long crossing = (long) (middle + 1) * (n - middle);
        int expected = (int) ((30000L * ranges - crossing) % 1_000_000_007L);
        if (new Solution().sumSubarrayMins(values) != expected) throw new AssertionError("Overflow");
    }
}
